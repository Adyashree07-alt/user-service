package com.nisum.user.Service;

import com.nisum.user.Enum.Status;
import com.nisum.user.Repository.UserRepository;
import com.nisum.user.dto.ApiResponse;
import com.nisum.user.dto.LoginRequestDTO;
import com.nisum.user.dto.SignUpRequestDTO;
import com.nisum.user.Entity.User;
import com.nisum.user.dto.UserResponseDTO;
import com.nisum.user.exception.InvalidCredentialsException;
import com.nisum.user.exception.UserNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public ApiResponse signUp(SignUpRequestDTO signUpRequestDTO) {

        User user = new User();
        user.setFirstName(signUpRequestDTO.getFirstName());
        user.setLastName(signUpRequestDTO.getLastName());
        Optional<User> existingEmail = userRepository.findByEmail(signUpRequestDTO.getEmail());
        if (existingEmail.isPresent()) {
            throw new InvalidCredentialsException("Email already exists for another user");
        }
        user.setEmail(signUpRequestDTO.getEmail());
        user.setPassword(signUpRequestDTO.getPassword());
        user.setMobileNumber(signUpRequestDTO.getMobileNumber());
        user.setStatus(Status.ACTIVE.name());

        User savedUser = userRepository.save(user);

        ApiResponse userResponse = new ApiResponse();
        userResponse.setStatus("SUCCESS");
        userResponse.setMessage("User registered successfully");


        return userResponse;
    }

    @Override
    public UserResponseDTO login(LoginRequestDTO loginRequestDto) {

        Optional<User> savedUser = userRepository.findByEmail(loginRequestDto.getEmail());

        if (savedUser.isEmpty()) {
            throw new UserNotFoundException("User not found ");
        }
        User existingUser = savedUser.get();
        if (!existingUser.getPassword().equals(loginRequestDto.getPassword())) {
            throw new InvalidCredentialsException("Invalid password");
        }

        UserResponseDTO logInDetails = new UserResponseDTO();
        logInDetails.setUserId(existingUser.getUserId());
        logInDetails.setFirstName(existingUser.getFirstName());
        logInDetails.setLastName(existingUser.getLastName());
        logInDetails.setEmail(existingUser.getEmail());
        logInDetails.setMobileNumber(existingUser.getMobileNumber());
        logInDetails.setStatus(existingUser.getStatus());

        return logInDetails;

    }

    @Override
    @Transactional
    public UserResponseDTO updateUser(Integer userId, SignUpRequestDTO signUpRequestDTO) {
        User existingUserDetails = null;

        Optional<User> userDetails = userRepository.findById(userId);

        if (userDetails.isPresent()) {
            existingUserDetails = userDetails.get();
            existingUserDetails.setFirstName(signUpRequestDTO.getFirstName());
            existingUserDetails.setLastName(signUpRequestDTO.getLastName());
            existingUserDetails.setEmail(signUpRequestDTO.getEmail());
            existingUserDetails.setMobileNumber(signUpRequestDTO.getMobileNumber());
            existingUserDetails.setPassword(signUpRequestDTO.getPassword());
            existingUserDetails.setStatus(Status.ACTIVE.name());

        } else {
            throw new UserNotFoundException("Invalid User Id so cannot update");
        }

        UserResponseDTO updateUserDetails = new UserResponseDTO();
        updateUserDetails.setUserId(existingUserDetails.getUserId());
        updateUserDetails.setFirstName(existingUserDetails.getFirstName());
        updateUserDetails.setLastName(existingUserDetails.getLastName());
        updateUserDetails.setEmail(existingUserDetails.getEmail());
        updateUserDetails.setMobileNumber(existingUserDetails.getMobileNumber());
        updateUserDetails.setStatus(existingUserDetails.getStatus());

        return updateUserDetails;
    }

    @Override
    public UserResponseDTO findById(Integer userId) {
        User existingOrderDetails = null;

        Optional<User> orderDetails = userRepository.findById(userId);

        if (orderDetails.isPresent()) {
            existingOrderDetails = orderDetails.get();
        } else {
            throw new UserNotFoundException("Invalid User");
        }

        UserResponseDTO findUserById = new UserResponseDTO();
        findUserById.setUserId(existingOrderDetails.getUserId());
        findUserById.setFirstName(existingOrderDetails.getFirstName());
        findUserById.setLastName(existingOrderDetails.getLastName());
        findUserById.setEmail(existingOrderDetails.getEmail());
        findUserById.setMobileNumber(existingOrderDetails.getMobileNumber());
        findUserById.setStatus(existingOrderDetails.getStatus());

        return findUserById;
    }
}
