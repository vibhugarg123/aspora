package com.aspora.demoproject.domains;

import com.aspora.demoproject.enums.AccountStatus;
import lombok.Data;

@Data
public class CreateAccountResponse {
  private Long id;
  private String accountNumber;
  private String accountHolderName;
  private Double balance;
  private AccountStatus status;
}
