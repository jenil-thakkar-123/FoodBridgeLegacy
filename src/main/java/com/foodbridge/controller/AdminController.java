package com.foodbridge.controller;

import com.foodbridge.dto.response.ApiResponse;
import com.foodbridge.dto.response.ClaimResponse;
import com.foodbridge.dto.response.DonationResponse;
import com.foodbridge.dto.response.UserResponse;
import com.foodbridge.entity.enums.UserRole;
import com.foodbridge.service.AdminService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Admin Controller
 * Base URL: /api/admin
 *
 * All endpoints require ADMIN role.
 *
 * Endpoints:
 *  - GET    /api/admin/users              → Get all users
 *  - GET    /api/admin/users/donors       → Get all donors
 *  - GET    /api/admin/users/receivers    → Get all receivers
 *  - GET    /api/admin/users/{id}         → Get user by ID
 *  - PUT    /api/admin/users/{id}/activate    → Activate user
 *  - PUT    /api/admin/users/{id}/deactivate  → Deactivate user
 *  - PUT    /api/admin/users/{id}/verify      → Verify user
 *  - GET    /api/admin/donations          → Get all donations
 *  - GET    /api/admin/claims             → Get all claims
 *  - GET    /api/admin/statistics         → Get dashboard statistics
 */
@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // ================= Helper: Check Admin Role =================

    private void checkAdmin(HttpServletRequest httpRequest) {
        Long userId = (Long) httpRequest.getAttribute("currentUserId");
        adminService.checkAdminRole(userId);
    }

    // ================= GET ALL USERS =================

    @GetMapping("/users")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers(HttpServletRequest httpRequest) {
        checkAdmin(httpRequest);
        
        List<UserResponse> users = adminService.getAllUsers();
        return ResponseEntity.ok(
                ApiResponse.success(users, "All users retrieved successfully")
        );
    }

    // ================= GET ALL DONORS =================

    @GetMapping("/users/donors")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllDonors(HttpServletRequest httpRequest) {
        checkAdmin(httpRequest);
        
        List<UserResponse> donors = adminService.getUsersByRole(UserRole.DONOR);
        return ResponseEntity.ok(
                ApiResponse.success(donors, "All donors retrieved successfully")
        );
    }

    // ================= GET ALL RECEIVERS =================

    @GetMapping("/users/receivers")
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllReceivers(HttpServletRequest httpRequest) {
        checkAdmin(httpRequest);
        
        List<UserResponse> receivers = adminService.getUsersByRole(UserRole.RECEIVER);
        return ResponseEntity.ok(
                ApiResponse.success(receivers, "All receivers retrieved successfully")
        );
    }

    // ================= GET USER BY ID =================

    @GetMapping("/users/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(
            @PathVariable("id") Long id,
            HttpServletRequest httpRequest) {
        checkAdmin(httpRequest);
        
        UserResponse user = adminService.getUserById(id);
        return ResponseEntity.ok(
                ApiResponse.success(user, "User retrieved successfully")
        );
    }

    // ================= ACTIVATE USER =================

    @PutMapping("/users/{id}/activate")
    public ResponseEntity<ApiResponse<UserResponse>> activateUser(
            @PathVariable("id") Long id,
            HttpServletRequest httpRequest) {
        checkAdmin(httpRequest);
        
        UserResponse user = adminService.activateUser(id);
        return ResponseEntity.ok(
                ApiResponse.success(user, "User activated successfully")
        );
    }

    // ================= DEACTIVATE USER =================

    @PutMapping("/users/{id}/deactivate")
    public ResponseEntity<ApiResponse<UserResponse>> deactivateUser(
            @PathVariable("id") Long id,
            HttpServletRequest httpRequest) {
        checkAdmin(httpRequest);
        
        UserResponse user = adminService.deactivateUser(id);
        return ResponseEntity.ok(
                ApiResponse.success(user, "User deactivated successfully")
        );
    }

    // ================= VERIFY USER =================

    @PutMapping("/users/{id}/verify")
    public ResponseEntity<ApiResponse<UserResponse>> verifyUser(
            @PathVariable("id") Long id,
            HttpServletRequest httpRequest) {
        checkAdmin(httpRequest);
        
        UserResponse user = adminService.verifyUser(id);
        return ResponseEntity.ok(
                ApiResponse.success(user, "User verified successfully")
        );
    }

    // ================= GET ALL DONATIONS =================

    @GetMapping("/donations")
    public ResponseEntity<ApiResponse<List<DonationResponse>>> getAllDonations(HttpServletRequest httpRequest) {
        checkAdmin(httpRequest);
        
        List<DonationResponse> donations = adminService.getAllDonations();
        return ResponseEntity.ok(
                ApiResponse.success(donations, "All donations retrieved successfully")
        );
    }

    // ================= GET ALL CLAIMS =================

    @GetMapping("/claims")
    public ResponseEntity<ApiResponse<List<ClaimResponse>>> getAllClaims(HttpServletRequest httpRequest) {
        checkAdmin(httpRequest);
        
        List<ClaimResponse> claims = adminService.getAllClaims();
        return ResponseEntity.ok(
                ApiResponse.success(claims, "All claims retrieved successfully")
        );
    }

    // ================= GET STATISTICS =================

    @GetMapping("/statistics")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getStatistics(HttpServletRequest httpRequest) {
        checkAdmin(httpRequest);
        
        Map<String, Object> stats = adminService.getStatistics();
        return ResponseEntity.ok(
                ApiResponse.success(stats, "Statistics retrieved successfully")
        );
    }
}