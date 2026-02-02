package com.foodbridge.controller;

import com.foodbridge.dto.request.DonationRequest;
import com.foodbridge.dto.response.ApiResponse;
import com.foodbridge.dto.response.DonationResponse;
import com.foodbridge.service.DonationService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Donation Controller
 * Base URL: /api/donations
 *
 * Endpoints:
 *  - POST   /api/donations          → Create donation (DONOR only)
 *  - GET    /api/donations          → Get all available donations
 *  - GET    /api/donations/nearby   → Get nearby donations (RECEIVER only)
 *  - GET    /api/donations/my       → Get my donations (DONOR only)
 *  - GET    /api/donations/{id}     → Get donation by ID
 */
@RestController
@RequestMapping("/donations")
public class DonationController {

    @Autowired
    private DonationService donationService;

    // ================= CREATE DONATION (DONOR) =================

    @PostMapping
    public ResponseEntity<ApiResponse<DonationResponse>> createDonation(
            @RequestBody DonationRequest request,
            HttpServletRequest httpRequest) {

        Long userId = (Long) httpRequest.getAttribute("currentUserId");
        DonationResponse donation = donationService.createDonation(request, userId);

        return ResponseEntity.ok(
                ApiResponse.success(donation, "Donation created successfully")
        );
    }

    // ================= GET ALL AVAILABLE DONATIONS =================

    @GetMapping
    public ResponseEntity<ApiResponse<List<DonationResponse>>> getAllAvailableDonations() {

        List<DonationResponse> donations = donationService.getAvailableDonations();

        return ResponseEntity.ok(
                ApiResponse.success(donations, "Available donations retrieved successfully")
        );
    }

    // ================= GET NEARBY DONATIONS (RECEIVER) =================

    @GetMapping("/nearby")
    public ResponseEntity<ApiResponse<List<DonationResponse>>> getNearbyDonations(
            @RequestParam(required = false) Double radius,
            HttpServletRequest httpRequest) {

        Long userId = (Long) httpRequest.getAttribute("currentUserId");
        List<DonationResponse> donations = donationService.getAvailableDonationsNearby(userId, radius);

        return ResponseEntity.ok(
                ApiResponse.success(donations, "Nearby donations retrieved successfully")
        );
    }

    // ================= GET MY DONATIONS (DONOR) =================

    @GetMapping("/my")
    public ResponseEntity<ApiResponse<List<DonationResponse>>> getMyDonations(
            HttpServletRequest httpRequest) {

        Long userId = (Long) httpRequest.getAttribute("currentUserId");
        List<DonationResponse> donations = donationService.getDonationsByDonor(userId);

        return ResponseEntity.ok(
                ApiResponse.success(donations, "Your donations retrieved successfully")
        );
    }

    // ================= GET DONATION BY ID =================

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DonationResponse>> getDonationById(@PathVariable("id") Long id) {

        DonationResponse donation = donationService.getDonationById(id);

        return ResponseEntity.ok(
                ApiResponse.success(donation, "Donation retrieved successfully")
        );
    }
 // ================= CANCEL DONATION (DONOR) =================

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<DonationResponse>> cancelDonation(
            @PathVariable("id") Long id,
            HttpServletRequest httpRequest) {

        Long userId = (Long) httpRequest.getAttribute("currentUserId");
        DonationResponse donation = donationService.cancelDonation(id, userId);

        return ResponseEntity.ok(
                ApiResponse.success(donation, "Donation cancelled successfully")
        );
    }
}