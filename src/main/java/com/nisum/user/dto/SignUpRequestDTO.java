package com.nisum.user.dto;


import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class SignUpRequestDTO {

    @NotBlank(message = "FirstName is required")
    private String firstName;

    private String lastName;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email should be in valid format")
    private String email;

    @NotNull(message = "Mobile number is required")
    private String mobileNumber;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    private String password;
}
