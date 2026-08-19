package com.nisum.user.dto;

import lombok.Data;

@Data
public class UserResponseDTO {

    private long userId;

    private String firstName;

    private String lastName;

    private String email;

    private String mobileNumber;

    private String status;
}
