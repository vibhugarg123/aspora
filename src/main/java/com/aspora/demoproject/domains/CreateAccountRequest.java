package com.aspora.demoproject.domains;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateAccountRequest {
  @NotBlank(message = "Account holder name is required")
  private String accountHolderName;

  @NotBlank(message = "Account number is required")
  private String accountNumber;
}
