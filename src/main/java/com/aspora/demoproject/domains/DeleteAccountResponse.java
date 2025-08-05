package com.aspora.demoproject.domains;

import com.aspora.demoproject.enums.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DeleteAccountResponse {
  private boolean success;
  private AccountStatus accountStatus;
  private String message;
}
