package com.example.user_service.controller;

import com.example.user_service.dto.request.CreateUserRequest;
import com.example.user_service.dto.responce.ApiResponse;
import com.example.user_service.dto.responce.UserResponse;
import com.example.user_service.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import java.time.LocalDateTime;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> CreateUser(@Valid @RequestBody CreateUserRequest request) {
        ResponseEntity<UserResponse> createdUser = userService.createUser(request);

        ApiResponse<UserResponse> response = ApiResponse.<UserResponse>builder()
                .success(true)
                .message("User created successfully")
                .data(createdUser.getBody())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.status(createdUser.getStatusCode()).body(response);
    }
}