-- Liquibase SQL for creating tables for all entities

CREATE TABLE Account (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    accountNumber VARCHAR(50) NOT NULL UNIQUE,
    balance DOUBLE NOT NULL,
    status VARCHAR(20) NOT NULL,
    createdAt DATETIME,
    updatedAt DATETIME
);

ALTER TABLE Account ADD COLUMN accountHolderName VARCHAR(100) NOT NULL AFTER id;

CREATE TABLE Transaction (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    sourceAccountId BIGINT,
    destinationAccountId BIGINT,
    amount DOUBLE NOT NULL,
    transactionType VARCHAR(20) NOT NULL,
    transactionStatus VARCHAR(20) NOT NULL,
    errorCode VARCHAR(50),
    failureReason VARCHAR(255),
    createdAt DATETIME,
    updatedAt DATETIME,
    CHECK (
        (transactionType = 'DEPOSIT' AND sourceAccountId IS NULL AND destinationAccountId IS NOT NULL) OR
        (transactionType = 'WITHDRAWAL' AND sourceAccountId IS NOT NULL AND destinationAccountId IS NULL) OR
        (transactionType = 'TRANSFER' AND sourceAccountId IS NOT NULL AND destinationAccountId IS NOT NULL)
    )
);

CREATE TABLE TransactionLimit (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    transactionType VARCHAR(20) NOT NULL,
    maxAmountPerTransaction DOUBLE,
    maxDailyAmount DOUBLE,
    maxTransactionsPerDay INT,
    isActive BOOLEAN,
    createdAt DATETIME,
    updatedAt DATETIME
);

-- Sample inserts for TransactionLimit
INSERT INTO TransactionLimit (transactionType, maxAmountPerTransaction, maxDailyAmount, maxTransactionsPerDay, isActive)
VALUES ('TRANSFER', 10000, 500000000, 10, TRUE);

INSERT INTO TransactionLimit (transactionType, maxAmountPerTransaction, maxDailyAmount, maxTransactionsPerDay, isActive)
VALUES ('DEPOSIT', 200000, 1000, 10, TRUE);

INSERT INTO TransactionLimit (transactionType, maxAmountPerTransaction, maxDailyAmount, maxTransactionsPerDay, isActive)
VALUES ('WITHDRAWAL', 50000, 20000000, 10, TRUE);

-- Add request_id column to Transaction table for idempotency
ALTER TABLE Transaction ADD COLUMN request_id VARCHAR(255);
-- Optionally, add a unique constraint for idempotency
ALTER TABLE Transaction ADD CONSTRAINT unique_request_id UNIQUE (request_id);

