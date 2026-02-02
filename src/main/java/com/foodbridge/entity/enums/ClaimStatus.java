package com.foodbridge.entity.enums;

public enum ClaimStatus {
    
    PENDING,    // Claim made, waiting for pickup
    VERIFIED,   // OTP verified, pickup confirmed
    CANCELLED,  // NGO cancelled the claim
    EXPIRED     // NGO didn't pick up in time
}
