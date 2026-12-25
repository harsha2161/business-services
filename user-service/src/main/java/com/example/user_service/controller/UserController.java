package com.example.user_service.controller;

import com.example.user_service.dto.request.CreateUserRequest;
import com.example.user_service.dto.request.UpdateUserRequest;
import com.example.user_service.dto.responce.ApiResponse;
import com.example.user_service.dto.responce.UserResponse;
import com.example.user_service.dto.responce.ListUserResponse;
import com.example.user_service.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@CrossOrigin
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> createUser(@Valid @RequestBody CreateUserRequest request) {
        ResponseEntity<UserResponse> result = userService.createUser(request);

        return ResponseEntity.status(result.getStatusCode()).body(ApiResponse.<UserResponse>builder()
                .success(true)
                .message("User created successfully")
                .data(result.getBody())
                .timestamp(LocalDateTime.now()).build());
    }

    @PutMapping("/{email}")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(@PathVariable String email, @Valid @RequestBody UpdateUserRequest request) {
        ResponseEntity<UserResponse> result = userService.updateUser(request, email);

        return ResponseEntity.status(result.getStatusCode()).body(ApiResponse.<UserResponse>builder()
                .success(true)
                .message("User updated successfully")
                .data(result.getBody())
                .timestamp(LocalDateTime.now())
                .build());
    }

    @DeleteMapping("/{email}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable String email) {
        userService.deleteUser(email);

        return ResponseEntity.ok(ApiResponse.<Void>builder().success(true)
                .message("User deleted successfully")
                .timestamp(LocalDateTime.now())
                .build());
    }

    @GetMapping()
    public ResponseEntity<ApiResponse<ListUserResponse>> getUserList() {

        ResponseEntity<ListUserResponse> result = userService.getUserList();

        return ResponseEntity.status(result.getStatusCode()).body(ApiResponse.<ListUserResponse>builder()
                .success(true)
                .message("Users retrieved successfully")
                .data(result.getBody())
                .timestamp(LocalDateTime.now())
                .build());
    }
    @GetMapping("/by-email/{email}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserByEmail(@PathVariable String email) {
        ResponseEntity<UserResponse> result = userService.getUserByEmail(email);

        return ResponseEntity.status(result.getStatusCode()).body(ApiResponse.<UserResponse>builder()
                .success(true)
                .message("User retrieved successfully")
                .data(result.getBody())
                .timestamp(LocalDateTime.now())
                .build());
    }
}