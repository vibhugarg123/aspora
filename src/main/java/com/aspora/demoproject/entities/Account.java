package com.aspora.demoproject.entities;

import com.aspora.demoproject.enums.AccountStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

@Entity
@Table(name = "Account")
@Getter
@Setter
@ToString(callSuper = true)
@Accessors(chain = true)
public class Account extends BaseEntity {
  private String accountHolderName;
  private String accountNumber;
  private Double balance;

  @Enumerated(EnumType.STRING)
  private AccountStatus status;
}
