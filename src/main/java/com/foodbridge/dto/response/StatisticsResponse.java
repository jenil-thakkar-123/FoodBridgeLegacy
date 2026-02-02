package com.foodbridge.dto.response;

import java.util.List;
import java.util.Map;

public class StatisticsResponse {

    // User Statistics
    private Long totalUsers;
    private Long totalDonors;
    private Long totalReceivers;
    private Long totalAdmins;
    private Long activeUsers;
    private Long verifiedUsers;

    // Donation Statistics
    private Long totalDonations;
    private Long availableDonations;
    private Long claimedDonations;
    private Long pickedUpDonations;
    private Long expiredDonations;
    private Long cancelledDonations;

    // Claim Statistics
    private Long totalClaims;
    private Long pendingClaims;
    private Long verifiedClaims;
    private Long cancelledClaims;
    private Long expiredClaims;

    // Impact Statistics
    private Long totalMealsServed;
    private Long successfulPickups;
    private Double successRate;

    // Time-based Statistics
    private Long donationsToday;
    private Long donationsThisWeek;
    private Long donationsThisMonth;
    private Long claimsToday;
    private Long claimsThisWeek;
    private Long claimsThisMonth;

    // Top Contributors
    private List<Map<String, Object>> topDonors;
    private List<Map<String, Object>> topReceivers;

    // ============ Constructors ============

    public StatisticsResponse() {
    }

    // ============ Getters and Setters ============

    public Long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(Long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public Long getTotalDonors() {
        return totalDonors;
    }

    public void setTotalDonors(Long totalDonors) {
        this.totalDonors = totalDonors;
    }

    public Long getTotalReceivers() {
        return totalReceivers;
    }

    public void setTotalReceivers(Long totalReceivers) {
        this.totalReceivers = totalReceivers;
    }

    public Long getTotalAdmins() {
        return totalAdmins;
    }

    public void setTotalAdmins(Long totalAdmins) {
        this.totalAdmins = totalAdmins;
    }

    public Long getActiveUsers() {
        return activeUsers;
    }

    public void setActiveUsers(Long activeUsers) {
        this.activeUsers = activeUsers;
    }

    public Long getVerifiedUsers() {
        return verifiedUsers;
    }

    public void setVerifiedUsers(Long verifiedUsers) {
        this.verifiedUsers = verifiedUsers;
    }

    public Long getTotalDonations() {
        return totalDonations;
    }

    public void setTotalDonations(Long totalDonations) {
        this.totalDonations = totalDonations;
    }

    public Long getAvailableDonations() {
        return availableDonations;
    }

    public void setAvailableDonations(Long availableDonations) {
        this.availableDonations = availableDonations;
    }

    public Long getClaimedDonations() {
        return claimedDonations;
    }

    public void setClaimedDonations(Long claimedDonations) {
        this.claimedDonations = claimedDonations;
    }

    public Long getPickedUpDonations() {
        return pickedUpDonations;
    }

    public void setPickedUpDonations(Long pickedUpDonations) {
        this.pickedUpDonations = pickedUpDonations;
    }

    public Long getExpiredDonations() {
        return expiredDonations;
    }

    public void setExpiredDonations(Long expiredDonations) {
        this.expiredDonations = expiredDonations;
    }

    public Long getCancelledDonations() {
        return cancelledDonations;
    }

    public void setCancelledDonations(Long cancelledDonations) {
        this.cancelledDonations = cancelledDonations;
    }

    public Long getTotalClaims() {
        return totalClaims;
    }

    public void setTotalClaims(Long totalClaims) {
        this.totalClaims = totalClaims;
    }

    public Long getPendingClaims() {
        return pendingClaims;
    }

    public void setPendingClaims(Long pendingClaims) {
        this.pendingClaims = pendingClaims;
    }

    public Long getVerifiedClaims() {
        return verifiedClaims;
    }

    public void setVerifiedClaims(Long verifiedClaims) {
        this.verifiedClaims = verifiedClaims;
    }

    public Long getCancelledClaims() {
        return cancelledClaims;
    }

    public void setCancelledClaims(Long cancelledClaims) {
        this.cancelledClaims = cancelledClaims;
    }

    public Long getExpiredClaims() {
        return expiredClaims;
    }

    public void setExpiredClaims(Long expiredClaims) {
        this.expiredClaims = expiredClaims;
    }

    public Long getTotalMealsServed() {
        return totalMealsServed;
    }

    public void setTotalMealsServed(Long totalMealsServed) {
        this.totalMealsServed = totalMealsServed;
    }

    public Long getSuccessfulPickups() {
        return successfulPickups;
    }

    public void setSuccessfulPickups(Long successfulPickups) {
        this.successfulPickups = successfulPickups;
    }

    public Double getSuccessRate() {
        return successRate;
    }

    public void setSuccessRate(Double successRate) {
        this.successRate = successRate;
    }

    public Long getDonationsToday() {
        return donationsToday;
    }

    public void setDonationsToday(Long donationsToday) {
        this.donationsToday = donationsToday;
    }

    public Long getDonationsThisWeek() {
        return donationsThisWeek;
    }

    public void setDonationsThisWeek(Long donationsThisWeek) {
        this.donationsThisWeek = donationsThisWeek;
    }

    public Long getDonationsThisMonth() {
        return donationsThisMonth;
    }

    public void setDonationsThisMonth(Long donationsThisMonth) {
        this.donationsThisMonth = donationsThisMonth;
    }

    public Long getClaimsToday() {
        return claimsToday;
    }

    public void setClaimsToday(Long claimsToday) {
        this.claimsToday = claimsToday;
    }

    public Long getClaimsThisWeek() {
        return claimsThisWeek;
    }

    public void setClaimsThisWeek(Long claimsThisWeek) {
        this.claimsThisWeek = claimsThisWeek;
    }

    public Long getClaimsThisMonth() {
        return claimsThisMonth;
    }

    public void setClaimsThisMonth(Long claimsThisMonth) {
        this.claimsThisMonth = claimsThisMonth;
    }

    public List<Map<String, Object>> getTopDonors() {
        return topDonors;
    }

    public void setTopDonors(List<Map<String, Object>> topDonors) {
        this.topDonors = topDonors;
    }

    public List<Map<String, Object>> getTopReceivers() {
        return topReceivers;
    }

    public void setTopReceivers(List<Map<String, Object>> topReceivers) {
        this.topReceivers = topReceivers;
    }
}