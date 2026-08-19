package com.nisum.user.exception;

import com.nisum.user.dto.ErrorResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice

public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleException(UserNotFoundException ex, HttpServletRequest request) {
        ErrorResponseDTO response = new ErrorResponseDTO();
        response.setMessage(ex.getMessage());
        response.setStatusCode("400");
        response.setPath(request.getRequestURI());
        response.setTimeStamp(LocalDateTime.now());

        return ResponseEntity.status(400).body(response);
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorResponseDTO> handlePasswordException(InvalidCredentialsException ex,
                                                                    HttpServletRequest request) {
        ErrorResponseDTO response = new ErrorResponseDTO();
        response.setMessage(ex.getMessage());
        response.setStatusCode("400");
        response.setPath(request.getRequestURI());
        response.setTimeStamp(LocalDateTime.now());

        return ResponseEntity.status(400).body(response);
    }
}
