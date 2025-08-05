package com.aspora.demoproject.services;

import com.aspora.demoproject.domains.BalanceTransferRequest;
import com.aspora.demoproject.domains.BalanceTransferResponse;

public interface BalanceTransferService {
  BalanceTransferResponse transfer(BalanceTransferRequest request);
}
