package com.example.user_service.service;

import com.example.user_service.dto.request.CreateUserRequest;
import com.example.user_service.dto.responce.UserResponse;
import org.springframework.http.ResponseEntity;

public interface UserService {
    public ResponseEntity<UserResponse>createUser(CreateUserRequest createUserRequest);
}