package com.aspora.demoproject.controllers;

import com.aspora.demoproject.domains.BalanceTransferRequest;
import com.aspora.demoproject.domains.BalanceTransferResponse;
import com.aspora.demoproject.services.BalanceTransferManager;
import com.aspora.demoproject.services.BalanceTransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/transfer")
public class BalanceTransactionController {

  private final BalanceTransferManager balanceTransferManager;

  @Autowired
  public BalanceTransactionController(BalanceTransferManager balanceTransferManager) {
    this.balanceTransferManager = balanceTransferManager;
  }

  @PostMapping
  public ResponseEntity<BalanceTransferResponse> transfer(
      @RequestBody BalanceTransferRequest request) {
    BalanceTransferService balanceTransferService =
        balanceTransferManager.getBalanceTransferService(request);
    BalanceTransferResponse response = balanceTransferService.transfer(request);
    return ResponseEntity.ok(response);
  }
}
