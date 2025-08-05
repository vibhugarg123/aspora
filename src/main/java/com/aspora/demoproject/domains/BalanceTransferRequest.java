package com.aspora.demoproject.domains;

import com.aspora.demoproject.enums.TransactionType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BalanceTransferRequest {
  @NotNull(message = "Transaction type is required")
  private TransactionType transactionType;

  // required for transfer/withdrawal
  private String sourceAccountNumber;

  // required for transfer/deposit
  private String destinationAccountNumber;

  @NotNull
  @DecimalMin(value = "0.00", message = "Amount must be greater than 0")
  private Double amount;

  @NotNull(message = "Request ID is required for idempotency")
  private String requestId;
}
