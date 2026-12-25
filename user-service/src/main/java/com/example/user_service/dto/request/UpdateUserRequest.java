
package com.example.user_service.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor

public class UpdateUserRequest{

        @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
        String username;

        @Size(max = 50, message = "First name cannot exceed 50 characters")
        String firstName;

        @Size(max = 50, message = "Last name cannot exceed 50 characters")
        String lastName;

        @Email(message = "Invalid email address")
        @Size(max = 100, message = "Email cannot exceed 100 characters")
        String email;

        @Size(max = 20, message = "Phone number cannot exceed 20 characters")
        String phoneNumber;

        String imageUrl;

}
