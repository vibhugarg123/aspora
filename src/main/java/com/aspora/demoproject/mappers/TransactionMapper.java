package com.aspora.demoproject.mappers;

import com.aspora.demoproject.domains.BalanceTransferRequest;
import com.aspora.demoproject.domains.BalanceTransferResponse;
import com.aspora.demoproject.entities.Transaction;
import com.aspora.demoproject.enums.ErrorCode;
import com.aspora.demoproject.enums.TransactionStatus;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
  TransactionMapper INSTANCE = Mappers.getMapper(TransactionMapper.class);

  @Mapping(target = "transactionType", source = "request.transactionType")
  @Mapping(target = "sourceAccountNumber", source = "request.sourceAccountNumber")
  @Mapping(target = "destinationAccountNumber", source = "request.destinationAccountNumber")
  @Mapping(target = "amount", source = "request.amount")
  @Mapping(target = "transactionStatus", expression = "java(status)")
  @Mapping(target = "errorCode", expression = "java(errorCode)")
  @Mapping(target = "failureReason", expression = "java(reason)")
  Transaction toTransaction(
      BalanceTransferRequest request, TransactionStatus status, ErrorCode errorCode, String reason);

  BalanceTransferResponse toBalanceTransferResponse(Transaction transaction);
}
