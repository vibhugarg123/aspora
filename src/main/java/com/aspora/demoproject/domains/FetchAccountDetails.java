package com.aspora.demoproject.domains;

import com.aspora.demoproject.enums.AccountStatus;
import lombok.Data;

@Data
public class FetchAccountDetails {
  private Long id;
  private String accountHolderName;
  private String accountNumber;
  private Double balance;
  private AccountStatus status;
}
