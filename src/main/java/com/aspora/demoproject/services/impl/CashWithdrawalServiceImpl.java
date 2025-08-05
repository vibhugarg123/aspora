package com.aspora.demoproject.services.impl;

import com.aspora.demoproject.domains.BalanceTransferRequest;
import com.aspora.demoproject.domains.BalanceTransferResponse;
import com.aspora.demoproject.enums.TransactionStatus;
import com.aspora.demoproject.services.BalanceTransferService;
import org.springframework.stereotype.Service;

@Service
public class CashWithdrawalServiceImpl implements BalanceTransferService {
    @Override
    public BalanceTransferResponse transfer(BalanceTransferRequest request) {
//    // Implement cash withdrawal logic here
//    BalanceTransferResponse response = new BalanceTransferResponse();
//    response.setSuccess(true);
//    response.setMessage("Cash withdrawal successful");
//    response.setStatus(TransactionStatus.COMPLETED);
//    response.setTransactionId(3L); // Replace with actual transaction ID
//    return response;
        return null;
    }
}
