package com.aspora.demoproject.entities;

import com.aspora.demoproject.enums.ErrorCode;
import com.aspora.demoproject.enums.TransactionStatus;
import com.aspora.demoproject.enums.TransactionType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

@Entity
@Table(name = "Transaction")
@Getter
@Setter
@ToString(callSuper = true)
@Accessors(chain = true)
public class Transaction extends BaseEntity {
    // can be null for deposit
    private String sourceAccountNumber;

    // can be null for withdrawal
    private String destinationAccountNumber;

    private Double amount;

    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

    @Enumerated(EnumType.STRING)
    private TransactionStatus transactionStatus;

    private String failureReason;

    @Enumerated(EnumType.STRING)
    private ErrorCode errorCode;

    @Column(name = "request_id")
    private String requestId;
}
