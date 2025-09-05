package com.admin.login_service.service;

import com.admin.login_service.dto.LoginRequest;
import com.admin.login_service.dto.LoginResponse;
import com.admin.login_service.dto.RegisterRequest;
import com.admin.login_service.dto.RegisterResponse;
import com.admin.login_service.entity.User;
import com.admin.login_service.exception.CustomException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserService userService;

    @Autowired
    public AuthService(UserService userService) {
        this.userService = userService;
    }

    // Handle registration
    public RegisterResponse register(RegisterRequest request) {
        if (userService.existsByUsername(request.getUsername())) {
            throw new CustomException("Username already exists!");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword()); // ⚠️ Still plain password, later we can add encryption
        user.setRole(request.getRole());

        userService.registerUser(user);

        return new RegisterResponse(true, "User registered successfully!");
    }

    // Handle login
    public LoginResponse login(LoginRequest request) {
        boolean isAuthenticated = userService.authenticate(
                request.getUsername(),
                request.getPassword()
        );

        if (!isAuthenticated) {
            throw new CustomException("Invalid username or password");
        }

        return new LoginResponse(true, "Login successful");
    }
}
