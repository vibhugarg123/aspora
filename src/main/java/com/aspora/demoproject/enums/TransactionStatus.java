package com.aspora.demoproject.enums;

import java.util.EnumSet;
import java.util.Set;

public enum TransactionStatus {
  DEEMED,
  COMPLETED,
  FAILED;

  public Set<TransactionStatus> allowedTransitions() {
    return switch (this) {
      case DEEMED -> EnumSet.of(COMPLETED, FAILED);
      case COMPLETED, FAILED -> EnumSet.noneOf(TransactionStatus.class);
    };
  }

  public boolean canTransitionTo(TransactionStatus nextStatus) {
    return allowedTransitions().contains(nextStatus);
  }
}
