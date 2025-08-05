package com.aspora.demoproject.services;

import com.aspora.demoproject.domains.BalanceTransferRequest;
import com.aspora.demoproject.enums.TransactionType;
import com.aspora.demoproject.services.impl.AccountToAccountTransferServiceImpl;
import com.aspora.demoproject.services.impl.CashDepositServiceImpl;
import com.aspora.demoproject.services.impl.CashWithdrawalServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class BalanceTransferManager {

  private final AccountToAccountTransferServiceImpl accountToAccountTransferServiceImpl;
  private final CashDepositServiceImpl cashDepositServiceImpl;
  private final CashWithdrawalServiceImpl cashWithdrawalServiceImpl;

  @Autowired
  public BalanceTransferManager(
      AccountToAccountTransferServiceImpl accountToAccountTransferServiceImpl,
      CashDepositServiceImpl cashDepositServiceImpl,
      CashWithdrawalServiceImpl cashWithdrawalServiceImpl) {
    this.accountToAccountTransferServiceImpl = accountToAccountTransferServiceImpl;
    this.cashDepositServiceImpl = cashDepositServiceImpl;
    this.cashWithdrawalServiceImpl = cashWithdrawalServiceImpl;
  }

  public BalanceTransferService getBalanceTransferService(BalanceTransferRequest request) {
    if (TransactionType.ACCOUNT_TRANSFER.equals(request.getTransactionType())) {
      return accountToAccountTransferServiceImpl;
    } else if (TransactionType.CASH_DEPOSIT.equals(request.getTransactionType())) {
      return cashDepositServiceImpl;
    } else if (TransactionType.CASH_WITHDRAWAL.equals(request.getTransactionType())) {
      return cashWithdrawalServiceImpl;
    } else {
      log.error("Unsupported transaction type: {}", request.getTransactionType());
      throw new IllegalArgumentException(
          "Unsupported transaction type: " + request.getTransactionType());
    }
  }
}
