package com.foodbridge.service;

import com.foodbridge.dao.ClaimDao;
import com.foodbridge.dao.DonationDao;
import com.foodbridge.dao.UserDao;
import com.foodbridge.dto.response.ClaimResponse;
import com.foodbridge.dto.response.DonationResponse;
import com.foodbridge.dto.response.UserResponse;
import com.foodbridge.entity.Claim;
import com.foodbridge.entity.Donation;
import com.foodbridge.entity.User;
import com.foodbridge.entity.enums.UserRole;
import com.foodbridge.exception.ResourceNotFoundException;
import com.foodbridge.exception.UnauthorizedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AdminService {

    @Autowired
    private UserDao userDao;

    @Autowired
    private DonationDao donationDao;

    @Autowired
    private ClaimDao claimDao;

    // ================= CHECK ADMIN =================

    public void checkAdminRole(Long userId) {
        User user = userDao.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        
        if (user.getRole() != UserRole.ADMIN) {
            throw new UnauthorizedException("Access denied. Admin role required.");
        }
    }

    // ================= GET ALL USERS =================

    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        List<User> users = userDao.findAll();
        return users.stream()
                .map(this::mapUserToResponse)
                .collect(Collectors.toList());
    }

    // ================= GET USERS BY ROLE =================

    @Transactional(readOnly = true)
    public List<UserResponse> getUsersByRole(UserRole role) {
        List<User> users = userDao.findByRole(role);
        return users.stream()
                .map(this::mapUserToResponse)
                .collect(Collectors.toList());
    }

    // ================= GET USER BY ID =================

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long userId) {
        User user = userDao.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        return mapUserToResponse(user);
    }

    // ================= GET ALL DONATIONS =================

    @Transactional(readOnly = true)
    public List<DonationResponse> getAllDonations() {
        List<Donation> donations = donationDao.findAll();
        return donations.stream()
                .map(this::mapDonationToResponse)
                .collect(Collectors.toList());
    }

    // ================= GET ALL CLAIMS =================

    @Transactional(readOnly = true)
    public List<ClaimResponse> getAllClaims() {
        List<Claim> claims = claimDao.findAll();
        return claims.stream()
                .map(this::mapClaimToResponse)
                .collect(Collectors.toList());
    }

    // ================= GET STATISTICS =================

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        
        // User stats
        List<User> allUsers = userDao.findAll();
        long totalUsers = allUsers.size();
        long totalDonors = allUsers.stream().filter(u -> u.getRole() == UserRole.DONOR).count();
        long totalReceivers = allUsers.stream().filter(u -> u.getRole() == UserRole.RECEIVER).count();
        long totalAdmins = allUsers.stream().filter(u -> u.getRole() == UserRole.ADMIN).count();
        
        stats.put("totalUsers", totalUsers);
        stats.put("totalDonors", totalDonors);
        stats.put("totalReceivers", totalReceivers);
        stats.put("totalAdmins", totalAdmins);
        
        // Donation stats
        List<Donation> allDonations = donationDao.findAll();
        long totalDonations = allDonations.size();
        long availableDonations = allDonations.stream()
                .filter(d -> d.getStatus() == com.foodbridge.entity.enums.DonationStatus.AVAILABLE).count();
        long claimedDonations = allDonations.stream()
                .filter(d -> d.getStatus() == com.foodbridge.entity.enums.DonationStatus.CLAIMED).count();
        long pickedUpDonations = allDonations.stream()
                .filter(d -> d.getStatus() == com.foodbridge.entity.enums.DonationStatus.PICKED_UP).count();
        long expiredDonations = allDonations.stream()
                .filter(d -> d.getStatus() == com.foodbridge.entity.enums.DonationStatus.EXPIRED).count();
        long cancelledDonations = allDonations.stream()
                .filter(d -> d.getStatus() == com.foodbridge.entity.enums.DonationStatus.CANCELLED).count();
        
        stats.put("totalDonations", totalDonations);
        stats.put("availableDonations", availableDonations);
        stats.put("claimedDonations", claimedDonations);
        stats.put("pickedUpDonations", pickedUpDonations);
        stats.put("expiredDonations", expiredDonations);
        stats.put("cancelledDonations", cancelledDonations);
        
        // Claim stats
        List<Claim> allClaims = claimDao.findAll();
        long totalClaims = allClaims.size();
        long pendingClaims = allClaims.stream()
                .filter(c -> c.getStatus() == com.foodbridge.entity.enums.ClaimStatus.PENDING).count();
        long verifiedClaims = allClaims.stream()
                .filter(c -> c.getStatus() == com.foodbridge.entity.enums.ClaimStatus.VERIFIED).count();
        long cancelledClaims = allClaims.stream()
                .filter(c -> c.getStatus() == com.foodbridge.entity.enums.ClaimStatus.CANCELLED).count();
        long expiredClaims = allClaims.stream()
                .filter(c -> c.getStatus() == com.foodbridge.entity.enums.ClaimStatus.EXPIRED).count();
        
        stats.put("totalClaims", totalClaims);
        stats.put("pendingClaims", pendingClaims);
        stats.put("verifiedClaims", verifiedClaims);
        stats.put("cancelledClaims", cancelledClaims);
        stats.put("expiredClaims", expiredClaims);
        
        return stats;
    }

    // ================= DEACTIVATE USER =================

    @Transactional
    public UserResponse deactivateUser(Long userId) {
        User user = userDao.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        
        user.setIsActive(false);
        User savedUser = userDao.save(user);
        return mapUserToResponse(savedUser);
    }

    // ================= ACTIVATE USER =================

    @Transactional
    public UserResponse activateUser(Long userId) {
        User user = userDao.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        
        user.setIsActive(true);
        User savedUser = userDao.save(user);
        return mapUserToResponse(savedUser);
    }

    // ================= VERIFY USER =================

    @Transactional
    public UserResponse verifyUser(Long userId) {
        User user = userDao.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        
        user.setIsVerified(true);
        User savedUser = userDao.save(user);
        return mapUserToResponse(savedUser);
    }

    // ================= MAPPING METHODS =================

    private UserResponse mapUserToResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setRole(user.getRole());
        response.setOrganizationName(user.getOrganizationName());
        response.setAddress(user.getAddress());
        response.setLatitude(user.getLatitude());
        response.setLongitude(user.getLongitude());
        response.setRegistrationNumber(user.getRegistrationNumber());
        response.setIsVerified(user.getIsVerified());
        response.setIsActive(user.getIsActive());
        response.setCreatedAt(user.getCreatedAt());
        return response;
    }

    private DonationResponse mapDonationToResponse(Donation donation) {
        DonationResponse response = new DonationResponse();
        response.setId(donation.getId());
        response.setTitle(donation.getTitle());
        response.setDescription(donation.getDescription());
        response.setFoodType(donation.getFoodType());
        response.setQuantity(donation.getQuantity());
        response.setServesCount(donation.getServesCount());
        response.setExpiryTime(donation.getExpiryTime());
        response.setStatus(donation.getStatus());
        response.setPickupAddress(donation.getPickupAddress());
        response.setLatitude(donation.getLatitude());
        response.setLongitude(donation.getLongitude());
        response.setContactPerson(donation.getContactPerson());
        response.setContactPhone(donation.getContactPhone());
        response.setCreatedAt(donation.getCreatedAt());
        
        // Donor info
        if (donation.getDonor() != null) {
            response.setDonorId(donation.getDonor().getId());
            response.setDonorName(donation.getDonor().getName());
            response.setDonorOrganization(donation.getDonor().getOrganizationName());
        }
        
        // Time remaining
        Duration duration = Duration.between(LocalDateTime.now(), donation.getExpiryTime());
        if (duration.isNegative()) {
            response.setTimeRemaining("Expired");
        } else {
            long hours = duration.toHours();
            long minutes = duration.toMinutesPart();
            response.setTimeRemaining(hours + "h " + minutes + "m remaining");
        }
        
        return response;
    }

    private ClaimResponse mapClaimToResponse(Claim claim) {
        ClaimResponse response = new ClaimResponse();
        response.setId(claim.getId());
        response.setStatus(claim.getStatus());
        response.setClaimedAt(claim.getClaimedAt());
        response.setPickupDeadline(claim.getPickupDeadline());
        response.setNotes(claim.getNotes());
        
        // Receiver info
        if (claim.getReceiver() != null) {
            response.setReceiverId(claim.getReceiver().getId());
            response.setReceiverName(claim.getReceiver().getName());
            response.setReceiverOrganization(claim.getReceiver().getOrganizationName());
            response.setReceiverPhone(claim.getReceiver().getPhone());
        }
        
        // Donation info (simplified)
        if (claim.getDonation() != null) {
            DonationResponse donationResponse = new DonationResponse();
            donationResponse.setId(claim.getDonation().getId());
            donationResponse.setTitle(claim.getDonation().getTitle());
            donationResponse.setStatus(claim.getDonation().getStatus());
            response.setDonation(donationResponse);
        }
        
        return response;
    }
}