package com.example.user_service.service;

import com.example.user_service.dto.request.CreateUserRequest;
import com.example.user_service.dto.request.UpdateUserRequest;
import com.example.user_service.dto.responce.UserResponse;
import com.example.user_service.dto.responce.ListUserResponse;
import org.springframework.http.ResponseEntity;
import java.util.UUID;

public interface UserService {
    ResponseEntity<UserResponse> createUser(CreateUserRequest createUserRequest);
    ResponseEntity<UserResponse> updateUser(UpdateUserRequest updateUserRequest, String email);
    void deleteUser(String email);
    ResponseEntity<UserResponse> getUserById(UUID id);
    ResponseEntity<UserResponse> getUserByEmail(String email);
    ResponseEntity<ListUserResponse> getUserList();
}
