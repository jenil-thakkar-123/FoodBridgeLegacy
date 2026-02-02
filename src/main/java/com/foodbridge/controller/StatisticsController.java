package com.foodbridge.controller;

import com.foodbridge.dto.response.ApiResponse;
import com.foodbridge.dto.response.StatisticsResponse;
import com.foodbridge.service.AdminService;
import com.foodbridge.service.StatisticsService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Statistics Controller
 * Base URL: /api/statistics
 *
 * Endpoints:
 *  - GET /api/statistics/dashboard    → Full dashboard (Admin only)
 *  - GET /api/statistics/my           → My statistics (Donor/Receiver)
 *  - GET /api/statistics/public       → Public statistics (No auth required)
 */
@RestController
@RequestMapping("/statistics")
public class StatisticsController {

    @Autowired
    private StatisticsService statisticsService;

    @Autowired
    private AdminService adminService;

    // ================= FULL DASHBOARD (ADMIN ONLY) =================

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<StatisticsResponse>> getDashboard(HttpServletRequest httpRequest) {
        
        Long userId = (Long) httpRequest.getAttribute("currentUserId");
        adminService.checkAdminRole(userId);

        StatisticsResponse stats = statisticsService.getCompleteStatistics();
        
        return ResponseEntity.ok(
                ApiResponse.success(stats, "Dashboard statistics retrieved successfully")
        );
    }

    // ================= MY STATISTICS (DONOR/RECEIVER) =================

    @GetMapping("/my")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getMyStatistics(HttpServletRequest httpRequest) {
        
        Long userId = (Long) httpRequest.getAttribute("currentUserId");
        String role = (String) httpRequest.getAttribute("currentUserRole");

        Map<String, Object> stats;
        
        if ("DONOR".equals(role)) {
            stats = statisticsService.getDonorStatistics(userId);
        } else if ("RECEIVER".equals(role)) {
            stats = statisticsService.getReceiverStatistics(userId);
        } else {
            // Admin can see complete stats
            StatisticsResponse fullStats = statisticsService.getCompleteStatistics();
            return ResponseEntity.ok(
                    ApiResponse.success(Map.of("dashboard", fullStats), "Statistics retrieved successfully")
            );
        }

        return ResponseEntity.ok(
                ApiResponse.success(stats, "Your statistics retrieved successfully")
        );
    }
 // ================= PUBLIC STATISTICS (NO AUTH) =================

    @GetMapping("/public")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getPublicStatistics() {
        
        StatisticsResponse fullStats = statisticsService.getCompleteStatistics();
        
        // Return only non-sensitive public stats
        Map<String, Object> publicStats = new HashMap<>();
        publicStats.put("totalDonors", fullStats.getTotalDonors());
        publicStats.put("totalReceivers", fullStats.getTotalReceivers());
        publicStats.put("totalDonations", fullStats.getTotalDonations());
        publicStats.put("successfulPickups", fullStats.getSuccessfulPickups());
        publicStats.put("totalMealsServed", fullStats.getTotalMealsServed());
        publicStats.put("successRate", fullStats.getSuccessRate());
        
        return ResponseEntity.ok(
                ApiResponse.success(publicStats, "Public statistics retrieved successfully")
        );
    }
}