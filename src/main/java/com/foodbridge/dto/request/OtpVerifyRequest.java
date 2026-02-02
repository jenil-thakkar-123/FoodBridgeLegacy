package com.foodbridge.dto.request;

public class OtpVerifyRequest {

    private Long claimId;
    private String otp;

    // ============ Constructors ============

    public OtpVerifyRequest() {
    }

    public OtpVerifyRequest(Long claimId, String otp) {
        this.claimId = claimId;
        this.otp = otp;
    }

    // ============ Getters and Setters ============

    public Long getClaimId() {
        return claimId;
    }

    public void setClaimId(Long claimId) {
        this.claimId = claimId;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }
}