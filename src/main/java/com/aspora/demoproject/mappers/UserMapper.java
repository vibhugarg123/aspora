package com.aspora.demoproject.mappers;

import com.aspora.demoproject.domains.CreateUserRequest;
import com.aspora.demoproject.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

  User toUser(CreateUserRequest request);
}
