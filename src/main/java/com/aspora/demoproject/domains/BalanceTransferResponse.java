package com.aspora.demoproject.domains;

import com.aspora.demoproject.enums.ErrorCode;
import com.aspora.demoproject.enums.TransactionStatus;
import lombok.Data;

@Data
public class BalanceTransferResponse {
  private Long transactionId;
  private TransactionStatus status;
  private ErrorCode errorCode;
}
