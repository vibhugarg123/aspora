package com.aspora.demoproject.services;

import com.aspora.demoproject.domains.CreateAccountRequest;
import com.aspora.demoproject.domains.CreateAccountResponse;
import com.aspora.demoproject.domains.DeleteAccountResponse;
import com.aspora.demoproject.domains.FetchAccountDetails;

public interface AccountService {
  CreateAccountResponse createAccount(CreateAccountRequest createAccountRequest);

  FetchAccountDetails getAccountById(Long id);

  FetchAccountDetails getAccountByAccountNumber(String accountNumber);

  DeleteAccountResponse deleteAccount(Long id);
}
