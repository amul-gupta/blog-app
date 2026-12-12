package com.blogapp.BlogApp.service;

import com.blogapp.BlogApp.dto.request.UserRequest;
import com.blogapp.BlogApp.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    // 1. Create
    UserResponse createUser(UserRequest request);

    // 2. Update
    UserResponse updateUser(Long id, UserRequest request);

    // 3. Delete
    void deleteUser(Long id);

    // 4. Get All
    List<UserResponse> getAllUsers();

    // 5. Get Single
    UserResponse getUserById(Long id);
}