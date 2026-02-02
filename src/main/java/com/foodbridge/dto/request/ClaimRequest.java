package com.foodbridge.dto.request;

public class ClaimRequest {

    private Long donationId;
    private String notes;

    // ============ Constructors ============

    public ClaimRequest() {
    }

    public ClaimRequest(Long donationId, String notes) {
        this.donationId = donationId;
        this.notes = notes;
    }

    // ============ Getters and Setters ============

    public Long getDonationId() {
        return donationId;
    }

    public void setDonationId(Long donationId) {
        this.donationId = donationId;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}