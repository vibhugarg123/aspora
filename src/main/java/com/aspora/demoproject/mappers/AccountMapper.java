package com.aspora.demoproject.mappers;

import com.aspora.demoproject.domains.CreateAccountRequest;
import com.aspora.demoproject.domains.CreateAccountResponse;
import com.aspora.demoproject.domains.FetchAccountDetails;
import com.aspora.demoproject.entities.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface AccountMapper {
  AccountMapper INSTANCE = Mappers.getMapper(AccountMapper.class);

  @Mapping(target = "balance", constant = "0.0")
  @Mapping(
      target = "status",
      expression = "java(com.aspora.demoproject.enums.AccountStatus.ACTIVE)")
  Account toEntity(CreateAccountRequest request);

  CreateAccountResponse toResponse(Account account);

  FetchAccountDetails mapToFetchAccountDetails(Account account);
}
