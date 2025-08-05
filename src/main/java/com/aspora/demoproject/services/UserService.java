package com.aspora.demoproject.services;

import com.aspora.demoproject.domains.CreateUserRequest;
import com.aspora.demoproject.domains.CreateUserResponse;

public interface UserService {
  CreateUserResponse addUser(CreateUserRequest request);
}
