package com.foodbridge.service;

import com.foodbridge.dao.ClaimDao;
import com.foodbridge.dao.DonationDao;
import com.foodbridge.dao.UserDao;
import com.foodbridge.dto.response.StatisticsResponse;
import com.foodbridge.entity.Claim;
import com.foodbridge.entity.Donation;
import com.foodbridge.entity.User;
import com.foodbridge.entity.enums.ClaimStatus;
import com.foodbridge.entity.enums.DonationStatus;
import com.foodbridge.entity.enums.UserRole;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class StatisticsService {

    @Autowired
    private UserDao userDao;

    @Autowired
    private DonationDao donationDao;

    @Autowired
    private ClaimDao claimDao;

    // ================= GET COMPLETE STATISTICS =================

    @Transactional(readOnly = true)
    public StatisticsResponse getCompleteStatistics() {
        StatisticsResponse stats = new StatisticsResponse();

        // Fetch all data
        List<User> allUsers = userDao.findAll();
        List<Donation> allDonations = donationDao.findAll();
        List<Claim> allClaims = claimDao.findAll();

        // User Statistics
        stats.setTotalUsers((long) allUsers.size());
        stats.setTotalDonors(allUsers.stream().filter(u -> u.getRole() == UserRole.DONOR).count());
        stats.setTotalReceivers(allUsers.stream().filter(u -> u.getRole() == UserRole.RECEIVER).count());
        stats.setTotalAdmins(allUsers.stream().filter(u -> u.getRole() == UserRole.ADMIN).count());
        stats.setActiveUsers(allUsers.stream().filter(u -> u.getIsActive() != null && u.getIsActive()).count());
        stats.setVerifiedUsers(allUsers.stream().filter(u -> u.getIsVerified() != null && u.getIsVerified()).count());

        // Donation Statistics
        stats.setTotalDonations((long) allDonations.size());
        stats.setAvailableDonations(allDonations.stream().filter(d -> d.getStatus() == DonationStatus.AVAILABLE).count());
        stats.setClaimedDonations(allDonations.stream().filter(d -> d.getStatus() == DonationStatus.CLAIMED).count());
        stats.setPickedUpDonations(allDonations.stream().filter(d -> d.getStatus() == DonationStatus.PICKED_UP).count());
        stats.setExpiredDonations(allDonations.stream().filter(d -> d.getStatus() == DonationStatus.EXPIRED).count());
        stats.setCancelledDonations(allDonations.stream().filter(d -> d.getStatus() == DonationStatus.CANCELLED).count());

        // Claim Statistics
        stats.setTotalClaims((long) allClaims.size());
        stats.setPendingClaims(allClaims.stream().filter(c -> c.getStatus() == ClaimStatus.PENDING).count());
        stats.setVerifiedClaims(allClaims.stream().filter(c -> c.getStatus() == ClaimStatus.VERIFIED).count());
        stats.setCancelledClaims(allClaims.stream().filter(c -> c.getStatus() == ClaimStatus.CANCELLED).count());
        stats.setExpiredClaims(allClaims.stream().filter(c -> c.getStatus() == ClaimStatus.EXPIRED).count());

        // Impact Statistics
        long totalMeals = allDonations.stream()
                .filter(d -> d.getStatus() == DonationStatus.PICKED_UP)
                .mapToLong(d -> d.getServesCount() != null ? d.getServesCount() : 0)
                .sum();
        stats.setTotalMealsServed(totalMeals);

        long successfulPickups = allDonations.stream()
                .filter(d -> d.getStatus() == DonationStatus.PICKED_UP)
                .count();
        stats.setSuccessfulPickups(successfulPickups);

        // Success Rate = (PickedUp / (PickedUp + Expired + Cancelled)) * 100
        long completedDonations = successfulPickups + stats.getExpiredDonations() + stats.getCancelledDonations();
        if (completedDonations > 0) {
            double successRate = (successfulPickups * 100.0) / completedDonations;
            stats.setSuccessRate(Math.round(successRate * 100.0) / 100.0); // Round to 2 decimal places
        } else {
            stats.setSuccessRate(0.0);
        }

        // Time-based Statistics
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startOfToday = LocalDate.now().atStartOfDay();
        LocalDateTime startOfWeek = LocalDate.now().minusDays(7).atStartOfDay();
        LocalDateTime startOfMonth = LocalDate.now().minusDays(30).atStartOfDay();

        // Donations by time period
        stats.setDonationsToday(allDonations.stream()
                .filter(d -> d.getCreatedAt() != null && d.getCreatedAt().isAfter(startOfToday))
                .count());
        stats.setDonationsThisWeek(allDonations.stream()
                .filter(d -> d.getCreatedAt() != null && d.getCreatedAt().isAfter(startOfWeek))
                .count());
        stats.setDonationsThisMonth(allDonations.stream()
                .filter(d -> d.getCreatedAt() != null && d.getCreatedAt().isAfter(startOfMonth))
                .count());

        // Claims by time period
        stats.setClaimsToday(allClaims.stream()
                .filter(c -> c.getClaimedAt() != null && c.getClaimedAt().isAfter(startOfToday))
                .count());
        stats.setClaimsThisWeek(allClaims.stream()
                .filter(c -> c.getClaimedAt() != null && c.getClaimedAt().isAfter(startOfWeek))
                .count());
        stats.setClaimsThisMonth(allClaims.stream()
                .filter(c -> c.getClaimedAt() != null && c.getClaimedAt().isAfter(startOfMonth))
                .count());

        // Top Donors (by number of donations)
        stats.setTopDonors(getTopDonors(allDonations, 5));

        // Top Receivers (by number of claims)
        stats.setTopReceivers(getTopReceivers(allClaims, 5));

        return stats;
    }

    // ================= GET TOP DONORS =================

    private List<Map<String, Object>> getTopDonors(List<Donation> donations, int limit) {
        // Group donations by donor
        Map<Long, List<Donation>> donationsByDonor = donations.stream()
                .filter(d -> d.getDonor() != null)
                .collect(Collectors.groupingBy(d -> d.getDonor().getId()));

        // Create list of donor stats
        List<Map<String, Object>> topDonors = new ArrayList<>();
        
        for (Map.Entry<Long, List<Donation>> entry : donationsByDonor.entrySet()) {
            List<Donation> donorDonations = entry.getValue();
            User donor = donorDonations.get(0).getDonor();

            Map<String, Object> donorStats = new HashMap<>();
            donorStats.put("userId", donor.getId());
            donorStats.put("name", donor.getName());
            donorStats.put("organizationName", donor.getOrganizationName());
            donorStats.put("totalDonations", donorDonations.size());
            donorStats.put("successfulDonations", donorDonations.stream()
                    .filter(d -> d.getStatus() == DonationStatus.PICKED_UP).count());
            donorStats.put("totalMealsProvided", donorDonations.stream()
                    .filter(d -> d.getStatus() == DonationStatus.PICKED_UP)
                    .mapToLong(d -> d.getServesCount() != null ? d.getServesCount() : 0)
                    .sum());

            topDonors.add(donorStats);
        }

        // Sort by total donations (descending) and limit
        return topDonors.stream()
                .sorted((a, b) -> Integer.compare(
                        (Integer) b.get("totalDonations"),
                        (Integer) a.get("totalDonations")))
                .limit(limit)
                .collect(Collectors.toList());
    }

    // ================= GET TOP RECEIVERS =================

    private List<Map<String, Object>> getTopReceivers(List<Claim> claims, int limit) {
        // Group claims by receiver
        Map<Long, List<Claim>> claimsByReceiver = claims.stream()
                .filter(c -> c.getReceiver() != null)
                .collect(Collectors.groupingBy(c -> c.getReceiver().getId()));

        // Create list of receiver stats
        List<Map<String, Object>> topReceivers = new ArrayList<>();
        
        for (Map.Entry<Long, List<Claim>> entry : claimsByReceiver.entrySet()) {
            List<Claim> receiverClaims = entry.getValue();
            User receiver = receiverClaims.get(0).getReceiver();

            Map<String, Object> receiverStats = new HashMap<>();
            receiverStats.put("userId", receiver.getId());
            receiverStats.put("name", receiver.getName());
            receiverStats.put("organizationName", receiver.getOrganizationName());
            receiverStats.put("totalClaims", receiverClaims.size());
            receiverStats.put("successfulPickups", receiverClaims.stream()
                    .filter(c -> c.getStatus() == ClaimStatus.VERIFIED).count());

            topReceivers.add(receiverStats);
        }

        // Sort by total claims (descending) and limit
        return topReceivers.stream()
                .sorted((a, b) -> Integer.compare(
                        (Integer) b.get("totalClaims"),
                        (Integer) a.get("totalClaims")))
                .limit(limit)
                .collect(Collectors.toList());
    }

    // ================= GET DONOR STATISTICS =================

    @Transactional(readOnly = true)
    public Map<String, Object> getDonorStatistics(Long donorId) {
        Map<String, Object> stats = new HashMap<>();

        List<Donation> donations = donationDao.findByDonorId(donorId);
        
        stats.put("totalDonations", donations.size());
        stats.put("availableDonations", donations.stream()
                .filter(d -> d.getStatus() == DonationStatus.AVAILABLE).count());
        stats.put("claimedDonations", donations.stream()
                .filter(d -> d.getStatus() == DonationStatus.CLAIMED).count());
        stats.put("pickedUpDonations", donations.stream()
                .filter(d -> d.getStatus() == DonationStatus.PICKED_UP).count());
        stats.put("expiredDonations", donations.stream()
                .filter(d -> d.getStatus() == DonationStatus.EXPIRED).count());
        stats.put("cancelledDonations", donations.stream()
                .filter(d -> d.getStatus() == DonationStatus.CANCELLED).count());
        
        long totalMealsProvided = donations.stream()
                .filter(d -> d.getStatus() == DonationStatus.PICKED_UP)
                .mapToLong(d -> d.getServesCount() != null ? d.getServesCount() : 0)
                .sum();
        stats.put("totalMealsProvided", totalMealsProvided);

        return stats;
    }

    // ================= GET RECEIVER STATISTICS =================

    @Transactional(readOnly = true)
    public Map<String, Object> getReceiverStatistics(Long receiverId) {
        Map<String, Object> stats = new HashMap<>();

        List<Claim> claims = claimDao.findByReceiverId(receiverId);
        
        stats.put("totalClaims", claims.size());
        stats.put("pendingClaims", claims.stream()
                .filter(c -> c.getStatus() == ClaimStatus.PENDING).count());
        stats.put("verifiedClaims", claims.stream()
                .filter(c -> c.getStatus() == ClaimStatus.VERIFIED).count());
        stats.put("cancelledClaims", claims.stream()
                .filter(c -> c.getStatus() == ClaimStatus.CANCELLED).count());
        stats.put("expiredClaims", claims.stream()
                .filter(c -> c.getStatus() == ClaimStatus.EXPIRED).count());

        return stats;
    }
}