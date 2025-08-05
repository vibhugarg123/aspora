package com.aspora.demoproject.services.impl;

import ch.qos.logback.core.util.StringUtil;
import com.aspora.demoproject.domains.BalanceTransferRequest;
import com.aspora.demoproject.domains.BalanceTransferResponse;
import com.aspora.demoproject.entities.Account;
import com.aspora.demoproject.entities.Transaction;
import com.aspora.demoproject.enums.AccountStatus;
import com.aspora.demoproject.enums.ErrorCode;
import com.aspora.demoproject.enums.TransactionStatus;
import com.aspora.demoproject.exceptions.AccountNotActiveException;
import com.aspora.demoproject.exceptions.AccountNotFoundException;
import com.aspora.demoproject.exceptions.InsufficientBalanceException;
import com.aspora.demoproject.mappers.TransactionMapper;
import com.aspora.demoproject.repositories.jpa.AccountRepository;
import com.aspora.demoproject.repositories.jpa.TransactionRepository;
import com.aspora.demoproject.services.BalanceTransferService;

import java.util.Optional;

import io.micrometer.common.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountToAccountTransferServiceImpl implements BalanceTransferService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;

    @Autowired
    public AccountToAccountTransferServiceImpl(
            AccountRepository accountRepository,
            TransactionRepository transactionRepository,
            TransactionMapper transactionMapper) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.transactionMapper = transactionMapper;
    }

    @Override
    @Transactional
    public BalanceTransferResponse transfer(BalanceTransferRequest request) {
        // Validate account numbers
        if (StringUtils.isEmpty(request.getSourceAccountNumber()) || StringUtils.isEmpty(request.getDestinationAccountNumber())) {
            throw new AccountNotFoundException("Source or destination account number missing");
        }
        // Idempotency check
        Optional<Transaction> existingTxn = transactionRepository.findByRequestId(request.getRequestId());
        if (existingTxn.isPresent()) {
            return transactionMapper.toBalanceTransferResponse(existingTxn.get());
        }
        // Fetch accounts by account number with pessimistic lock
        Optional<Account> sourceOpt = accountRepository.findByAccountNumberForUpdate(request.getSourceAccountNumber());
        Optional<Account> destOpt = accountRepository.findByAccountNumberForUpdate(request.getDestinationAccountNumber());
        validateTransferRequest(request, sourceOpt, destOpt);

        Account source = sourceOpt.get();
        Account dest = destOpt.get();

        source.setBalance(source.getBalance() - request.getAmount());
        dest.setBalance(dest.getBalance() + request.getAmount());
        accountRepository.save(source);
        accountRepository.save(dest);
        Transaction txn =
                transactionMapper.toTransaction(
                        request, TransactionStatus.COMPLETED, ErrorCode.SUCCESS, "transaction is successful");
        txn.setRequestId(request.getRequestId()); // Ensure requestId is set for idempotency
        transactionRepository.save(txn);
        return transactionMapper.toBalanceTransferResponse(txn);
    }

    private void validateTransferRequest(
            BalanceTransferRequest request, Optional<Account> sourceOpt, Optional<Account> destOpt) {
        if (sourceOpt.isEmpty() || destOpt.isEmpty()) {
            throw new AccountNotFoundException("Source or destination account missing");
        }
        if (!sourceOpt.get().getStatus().equals(AccountStatus.ACTIVE)
                || !destOpt.get().getStatus().equals(AccountStatus.ACTIVE)) {
            throw new AccountNotActiveException("Source or destination account is inactive");
        }
        if (sourceOpt.get().getBalance() < request.getAmount()) {
            throw new InsufficientBalanceException(
                    "Balance is insufficient for transfer in source account");
        }
    }
}
