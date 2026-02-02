package com.foodbridge.controller;


import com.foodbridge.dto.request.LoginRequest;

import com.foodbridge.dto.request.RegisterRequest;
import com.foodbridge.dto.response.ApiResponse;
import com.foodbridge.dto.response.AuthResponse;
import com.foodbridge.service.AuthService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


/**
 * Authentication Controller
 * Base URL: /api/auth
 *
 * Endpoints:
 *  - POST /api/auth/register
 *  - POST /api/auth/login
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;
    
    @Autowired
    private com.foodbridge.dao.UserDao userDao;
    // ================= REGISTER =================

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> register(@RequestBody RegisterRequest request) {
        AuthResponse authResponse = authService.register(request);
        return ResponseEntity.ok(
                ApiResponse.success(authResponse, "User registered successfully")
        );
    }

    // ================= LOGIN =================

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@RequestBody LoginRequest request) {
        AuthResponse authResponse = authService.login(request);
        return ResponseEntity.ok(
                ApiResponse.success(authResponse, "Login successful")
        );
    }
 // ================= GET MY PROFILE =================

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<AuthResponse>> getMyProfile(HttpServletRequest httpRequest) {
        
        Long userId = (Long) httpRequest.getAttribute("currentUserId");
        String email = (String) httpRequest.getAttribute("currentUserEmail");
        String role = (String) httpRequest.getAttribute("currentUserRole");
        
        // Fetch full user details from database
        com.foodbridge.entity.User user = userDao.findById(userId)
                .orElseThrow(() -> new com.foodbridge.exception.ResourceNotFoundException("User not found"));
        
        AuthResponse response = new AuthResponse();
        response.setUserId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setOrganizationName(user.getOrganizationName());
        response.setToken(null); // No new token needed
        
        return ResponseEntity.ok(
                ApiResponse.success(response, "Profile retrieved successfully")
        );
    }
}