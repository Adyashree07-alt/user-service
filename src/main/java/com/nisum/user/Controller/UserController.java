package com.nisum.user.Controller;


import com.nisum.user.Service.UserService;
import com.nisum.user.dto.ApiResponse;
import com.nisum.user.dto.LoginRequestDTO;
import com.nisum.user.dto.SignUpRequestDTO;
import com.nisum.user.dto.UserResponseDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/signUp")
    @CrossOrigin(origins = "http://localhost:5173")
    public ResponseEntity<ApiResponse> signUp(@Valid @RequestBody SignUpRequestDTO signUpRequestDTO) {
        ApiResponse savedUserResponse = userService.signUp(signUpRequestDTO);
        return ResponseEntity.ok().body(savedUserResponse);
    }

    @GetMapping("/findById/{userId}")
    public ResponseEntity<UserResponseDTO> findById(@PathVariable Integer userId) {
        UserResponseDTO findUserById = userService.findById(userId);
        return ResponseEntity.ok().body(findUserById);
    }

    @PostMapping("/login")
    @CrossOrigin(origins = "http://localhost:5173")
    public ResponseEntity<UserResponseDTO> login(@RequestBody
                                                 @Valid LoginRequestDTO loginRequestDTO) {
        UserResponseDTO loginUser = userService.login(loginRequestDTO);
        return ResponseEntity.ok().body(loginUser);
    }

    @PutMapping("/updateUser/{userId}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable Integer userId,
                                                      @Valid @RequestBody SignUpRequestDTO signUpRequestDTO) {
        UserResponseDTO updateUserDetails = userService.updateUser(userId, signUpRequestDTO);
        return ResponseEntity.ok().body(updateUserDetails);
    }
}
