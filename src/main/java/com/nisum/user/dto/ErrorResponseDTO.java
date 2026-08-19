package com.nisum.user.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ErrorResponseDTO {

    private String statusCode;

    private String message;

    private LocalDateTime timeStamp;

    private String path;
}
