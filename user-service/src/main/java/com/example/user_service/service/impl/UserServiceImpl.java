package com.example.user_service.service.impl;

import com.example.user_service.dto.request.CreateUserRequest;
import com.example.user_service.dto.request.UpdateUserRequest;
import com.example.user_service.dto.responce.UserResponse;
import com.example.user_service.dto.responce.ListUserResponse;
import com.example.user_service.entity.User;
import com.example.user_service.enums.Role;
import com.example.user_service.exception.EmailAlreadyExistsException;
import com.example.user_service.exception.ResourceNotFoundException;
import com.example.user_service.repository.UserRepository;
import com.example.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public ResponseEntity<UserResponse> createUser(CreateUserRequest data) {

        if (userRepository.findByEmail(data.getEmail()).isPresent()) {
            throw new EmailAlreadyExistsException("Email already exists!");
        }
        User user = new User();

        user.setUsername(data.getUsername());
        user.setEmail(data.getEmail());
        user.setPassword(passwordEncoder.encode(data.getPassword()));
        user.setFirstName(data.getFirstName());
        user.setLastName(data.getLastName());
        user.setImageUrl(data.getImageUrl());
        user.setPhoneNumber(data.getPhoneNumber());
        user.setRole(Role.CUSTOMER);

        userRepository.save(user);

        UserResponse userResponse = UserResponse.builder()
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .imageUrl(user.getImageUrl())
                .role(user.getRole())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(userResponse);
    }

    @Override
    public ResponseEntity<UserResponse> updateUser(UpdateUserRequest data, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found!"));

        if (data.getEmail() != null && !data.getEmail().equals(user.getEmail())
                && userRepository.existsByEmail(data.getEmail())) {
            throw new EmailAlreadyExistsException("Email already exists!");
        }

        if (data.getUsername() != null) user.setUsername(data.getUsername());
        if (data.getFirstName() != null) user.setFirstName(data.getFirstName());
        if (data.getLastName() != null) user.setLastName(data.getLastName());
        if (data.getEmail() != null) user.setEmail(data.getEmail());
        if (data.getPhoneNumber() != null) user.setPhoneNumber(data.getPhoneNumber());
        if (data.getImageUrl() != null) user.setImageUrl(data.getImageUrl());

        userRepository.save(user);

        UserResponse response = UserResponse.builder()
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .imageUrl(user.getImageUrl())
                .role(user.getRole())
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Override
    public void deleteUser(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found!"));

        userRepository.delete(user);

        ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<UserResponse> getUserById(UUID id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found!"));

        UserResponse response = UserResponse.builder()
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .imageUrl(user.getImageUrl())
                .role(user.getRole())
                .build();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Override
    public ResponseEntity<UserResponse> getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found!"));
        UserResponse response = UserResponse.builder()
                .username(user.getUsername())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .imageUrl(user.getImageUrl())
                .role(user.getRole())
                .build();
        return ResponseEntity.ok(response);
    }
    @Override
    public ResponseEntity<ListUserResponse> getUserList() {
        ListUserResponse response = ListUserResponse.builder()
                .users(userRepository.findAll().stream()
                        .map(user -> UserResponse.builder()
                                .username(user.getUsername())
                                .firstName(user.getFirstName())
                                .lastName(user.getLastName())
                                .email(user.getEmail())
                                .phoneNumber(user.getPhoneNumber())
                                .imageUrl(user.getImageUrl())
                                .role(user.getRole())
                                .build())
                        .collect(Collectors.toList()))
                .build();
        return ResponseEntity.ok(response);
    }
}

//
//    @Override
//    public ResponseEntity<ApiResponseDTO> login(LoginRequestDTO loginRequestDTO) {
//
//        User user = userRepository.findByEmail(loginRequestDTO.getEmail())
//                .orElseThrow(() -> new ResourceNotFoundException("Email Not Found"));
//
//        if (user.isBlocked()) {
//            throw new UserBlockedException("Blocked");
//        }
//
//        if (!passwordEncoder.matches(
//                loginRequestDTO.getPassword(),
//                user.getPassword())) {
//            throw new UserBlockedException("Invalid password");
//        }
//
//        String accessToken = jwtService.generateAccessToken(
//                String.valueOf(user.getUserID()),
//                user.getRole().name()
//        );
//
//        RefreshToken refreshToken =
//                refreshTokenService.createRefreshToken(user);
//
//        LoginResponseDTO loginResponse =
//                LoginResponseDTO.builder()
//                        .accessToken(accessToken)
//                        .refreshToken(refreshToken.getToken())
//                        .userId(user.getUserID())
//                        .firstName(user.getFirstName())
//                        .email(user.getEmail())
//                        .role(user.getRole().name())
//                        .build();
//
//        ApiResponseDTO apiResponseDTO = ApiResponseDTO.builder()
//                .message("Login successful")
//                .status(HttpStatus.OK)
//                .data(loginResponse)
//                .build();
//
//        return new ResponseEntity<>(apiResponseDTO, HttpStatus.OK);
//    }
//
//    @Override
//    public ResponseEntity<ApiResponseDTO> refreshAccessToken(String refreshToken) {
//
//        RefreshToken storedToken = refreshTokenService.verifyRefreshToken(refreshToken);
//
//        User user = storedToken.getUser();
//
//        if (user.isBlocked()) {
//            throw new UserBlockedException(
//                    "User account is blocked"
//            );
//        }
//
//        String newAccessToken =
//                jwtService.generateAccessToken(
//                        String.valueOf(user.getUserID()),
//                        user.getRole().name()
//                );
//
//        LoginResponseDTO loginResponseDTO = LoginResponseDTO.builder()
//                        .accessToken(newAccessToken)
//                        .refreshToken(storedToken.getToken())
//                        .userId(user.getUserID())
//                        .firstName(user.getFirstName())
//                        .email(user.getEmail())
//                        .role(user.getRole().name())
//                        .build();
//
//        ApiResponseDTO apiResponseDTO = ApiResponseDTO.builder()
//                .message("access token refreshed")
//                .status(HttpStatus.OK)
//                .data(loginResponseDTO)
//                .build();
//
//        return new ResponseEntity<>(apiResponseDTO, HttpStatus.OK);
//    }
//
//    @Override
//    public ResponseEntity<ApiResponseDTO> logout(String refreshToken) {
//        refreshTokenService.revokeToken(refreshToken);
//
//        ApiResponseDTO apiResponseDTO = ApiResponseDTO.builder()
//                .message("Logout successful")
//                .status(HttpStatus.OK)
//                .data(null)
//                .build();
//
//        return new ResponseEntity<>(apiResponseDTO, HttpStatus.OK);
//    }
//
//    }
//
