package com.aspora.demoproject.entities;

import com.aspora.demoproject.enums.TransactionType;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

@Entity
@Table(name = "TransactionLimit")
@Getter
@Setter
@ToString(callSuper = true)
@Accessors(chain = true)
public class TransactionLimit extends BaseEntity {
  private TransactionType transactionType; // limit applies per transaction type
  private Double maxAmountPerTransaction;
  private Boolean isActive;
  // could be global or user-specific, depending on your design
}
