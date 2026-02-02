package com.foodbridge.controller;

import com.foodbridge.dto.request.ClaimRequest;
import com.foodbridge.dto.request.OtpVerifyRequest;
import com.foodbridge.dto.response.ApiResponse;
import com.foodbridge.dto.response.ClaimResponse;
import com.foodbridge.service.ClaimService;
import com.foodbridge.service.OtpService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Claim Controller
 * Base URL: /api/claims
 *
 * Endpoints:
 *  - POST   /api/claims              → Claim a donation (RECEIVER only)
 *  - GET    /api/claims              → Get my claims (RECEIVER only)
 *  - GET    /api/claims/{id}         → Get claim by ID
 *  - POST   /api/claims/verify-otp   → Verify OTP (DONOR only)
 */
@RestController
@RequestMapping("/claims")
public class ClaimController {

    @Autowired
    private ClaimService claimService;

    @Autowired
    private OtpService otpService;

    // ================= CLAIM A DONATION (RECEIVER/NGO) =================

    @PostMapping
    public ResponseEntity<ApiResponse<ClaimResponse>> claimDonation(
            @RequestBody ClaimRequest request,
            HttpServletRequest httpRequest) {

        Long userId = (Long) httpRequest.getAttribute("currentUserId");
        ClaimResponse claim = claimService.claimDonation(request, userId);

        return ResponseEntity.ok(
                ApiResponse.success(claim, "Donation claimed successfully. Show the OTP to the donor for pickup.")
        );
    }

    // ================= GET MY CLAIMS (RECEIVER/NGO) =================

    @GetMapping
    public ResponseEntity<ApiResponse<List<ClaimResponse>>> getMyClaims(
            HttpServletRequest httpRequest) {

        Long userId = (Long) httpRequest.getAttribute("currentUserId");
        List<ClaimResponse> claims = claimService.getClaimsByReceiver(userId);

        return ResponseEntity.ok(
                ApiResponse.success(claims, "Your claims retrieved successfully")
        );
    }

    // ================= GET CLAIM BY ID =================

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ClaimResponse>> getClaimById(@PathVariable("id") Long id) {

        ClaimResponse claim = claimService.getClaimById(id);

        return ResponseEntity.ok(
                ApiResponse.success(claim, "Claim retrieved successfully")
        );
    }

    // ================= VERIFY OTP (DONOR) =================

    @PostMapping("/verify-otp")
    public ResponseEntity<ApiResponse<String>> verifyOtp(
            @RequestBody OtpVerifyRequest request,
            HttpServletRequest httpRequest) {

        otpService.verifyOtp(request);

        return ResponseEntity.ok(
                ApiResponse.success("OTP verified successfully. Food pickup confirmed!")
        );
    }
 // ================= CANCEL CLAIM (RECEIVER/NGO) =================

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<ClaimResponse>> cancelClaim(
            @PathVariable("id") Long id,
            HttpServletRequest httpRequest) {

        Long userId = (Long) httpRequest.getAttribute("currentUserId");
        ClaimResponse claim = claimService.cancelClaim(id, userId);

        return ResponseEntity.ok(
                ApiResponse.success(claim, "Claim cancelled successfully. Donation is now available for others.")
        );
    }
}