package com.aspora.demoproject.controllers;

import com.aspora.demoproject.domains.CreateAccountRequest;
import com.aspora.demoproject.domains.CreateAccountResponse;
import com.aspora.demoproject.domains.DeleteAccountResponse;
import com.aspora.demoproject.domains.FetchAccountDetails;
import com.aspora.demoproject.services.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/accounts")
public class AccountController {

  private final AccountService accountService;

  @Autowired
  public AccountController(AccountService accountService) {
    this.accountService = accountService;
  }

  @PostMapping
  public ResponseEntity<CreateAccountResponse> createAccount(
      @Valid @RequestBody CreateAccountRequest request) {
    CreateAccountResponse createAccountResponse = accountService.createAccount(request);
    return ResponseEntity.ok(createAccountResponse);
  }

  @GetMapping("/id/{id}")
  public ResponseEntity<FetchAccountDetails> getAccountById(@PathVariable Long id) {
    FetchAccountDetails fetchAccountDetails = accountService.getAccountById(id);
    return ResponseEntity.ok(fetchAccountDetails);
  }

  @GetMapping("/accountNumber/{accountNumber}")
  public ResponseEntity<FetchAccountDetails> getAccountByAccountNumber(
      @PathVariable String accountNumber) {
    FetchAccountDetails fetchAccountDetails =
        accountService.getAccountByAccountNumber(accountNumber);
    return ResponseEntity.ok(fetchAccountDetails);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<DeleteAccountResponse> deleteAccount(@PathVariable Long id) {
    DeleteAccountResponse response = accountService.deleteAccount(id);
    return ResponseEntity.ok(response);
  }
}
