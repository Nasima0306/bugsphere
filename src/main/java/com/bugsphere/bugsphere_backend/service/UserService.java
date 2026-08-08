package com.bugsphere.bugsphere_backend.service;

import com.bugsphere.bugsphere_backend.dto.CreateUserRequest;
import com.bugsphere.bugsphere_backend.dto.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse createUser(CreateUserRequest request);

    List<UserResponse> getAllUsers();

    UserResponse getUserById(Long id);

}