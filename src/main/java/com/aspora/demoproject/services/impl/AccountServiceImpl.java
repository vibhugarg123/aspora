package com.aspora.demoproject.services.impl;

import com.aspora.demoproject.domains.CreateAccountRequest;
import com.aspora.demoproject.domains.CreateAccountResponse;
import com.aspora.demoproject.domains.DeleteAccountResponse;
import com.aspora.demoproject.domains.FetchAccountDetails;
import com.aspora.demoproject.entities.Account;
import com.aspora.demoproject.enums.AccountStatus;
import com.aspora.demoproject.exceptions.AccountNotFoundException;
import com.aspora.demoproject.mappers.AccountMapper;
import com.aspora.demoproject.repositories.jpa.AccountRepository;
import com.aspora.demoproject.services.AccountService;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AccountServiceImpl implements AccountService {

  private final AccountRepository accountRepository;

  private final AccountMapper accountMapper;

  @Autowired
  public AccountServiceImpl(AccountRepository accountRepository, AccountMapper accountMapper) {
    this.accountRepository = accountRepository;
    this.accountMapper = accountMapper;
  }

  @Override
  public CreateAccountResponse createAccount(CreateAccountRequest createAccountRequest) {
    Account account = accountMapper.toEntity(createAccountRequest);
    Account saved = accountRepository.save(account);
    return accountMapper.toResponse(saved);
  }

  @Override
  public FetchAccountDetails getAccountById(Long id) {
    Optional<Account> account = accountRepository.findById(id);
    if (account.isEmpty()) {
      throw new AccountNotFoundException(String.format("account id %d does not exist", id));
    }
    return accountMapper.mapToFetchAccountDetails(account.get());
  }

  @Override
  public FetchAccountDetails getAccountByAccountNumber(String accountNumber) {
    Optional<Account> account = accountRepository.findByAccountNumber(accountNumber);
    if (account.isEmpty()) {
      throw new AccountNotFoundException(
          String.format("account with account number %s does not exist", accountNumber));
    }
    return accountMapper.mapToFetchAccountDetails(account.get());
  }

  @Override
  public DeleteAccountResponse deleteAccount(Long id) {
    Optional<Account> accountOpt = accountRepository.findById(id);
    if (accountOpt.isPresent()) {
      Account account = accountOpt.get();
      account.setStatus(AccountStatus.INACTIVE);
      accountRepository.save(account);
      return new DeleteAccountResponse(true, account.getStatus(), "Account status set to INACTIVE");
    }
    throw new AccountNotFoundException(String.format("account id %d does not exist", id));
  }
}
