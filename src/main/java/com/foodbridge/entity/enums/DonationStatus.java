package com.foodbridge.entity.enums;

public enum DonationStatus {
    
    AVAILABLE,   // Food is available for claiming
    CLAIMED,     // An NGO has claimed this food
    PICKED_UP,   // Food has been picked up (OTP verified)
    EXPIRED,     // Food expired before anyone claimed it
    CANCELLED    // Donor cancelled the donation
}