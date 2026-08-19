package com.nisum.user.Service;

import com.nisum.user.dto.ApiResponse;
import com.nisum.user.dto.LoginRequestDTO;
import com.nisum.user.dto.SignUpRequestDTO;
import com.nisum.user.dto.UserResponseDTO;

public interface UserService {

    ApiResponse signUp(SignUpRequestDTO signUpRequestDTO);

    UserResponseDTO login(LoginRequestDTO loginRequestDto);

    UserResponseDTO updateUser(Integer userId, SignUpRequestDTO signUpRequestDTO);

    UserResponseDTO findById(Integer userId);
}
