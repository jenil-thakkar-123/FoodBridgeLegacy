package com.foodbridge.service;

import com.foodbridge.dao.DonationDao;
import com.foodbridge.exception.ResourceNotFoundException;
import com.foodbridge.exception.UnauthorizedException;
import com.foodbridge.dao.UserDao;
import com.foodbridge.dto.request.DonationRequest;
import com.foodbridge.dto.response.DonationResponse;
import com.foodbridge.entity.Donation;
import com.foodbridge.entity.User;
import com.foodbridge.entity.enums.DonationStatus;
import com.foodbridge.entity.enums.UserRole;
import com.foodbridge.exception.ResourceNotFoundException;
import com.foodbridge.exception.UnauthorizedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DonationService {

    @Autowired
    private DonationDao donationDao;

    @Autowired
    private UserDao userDao;

    @Transactional
    public DonationResponse createDonation(DonationRequest request, Long donorId) {
        User donor = userDao.findById(donorId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (donor.getRole() != UserRole.DONOR) {
            throw new UnauthorizedException("Only donors can create donations");
        }

        Donation donation = new Donation();
        donation.setTitle(request.getTitle());
        donation.setDescription(request.getDescription());
        donation.setFoodType(request.getFoodType());
        donation.setQuantity(request.getQuantity());
        donation.setServesCount(request.getServesCount());
        donation.setExpiryTime(LocalDateTime.now().plusHours(request.getExpiryHours()));
        donation.setStatus(DonationStatus.AVAILABLE);
        donation.setPickupAddress(request.getPickupAddress() != null ? 
                request.getPickupAddress() : donor.getAddress());
        donation.setLatitude(request.getLatitude() != null ? 
                request.getLatitude() : donor.getLatitude());
        donation.setLongitude(request.getLongitude() != null ? 
                request.getLongitude() : donor.getLongitude());
        donation.setPickupInstructions(request.getPickupInstructions());
        donation.setContactPerson(request.getContactPerson() != null ? 
                request.getContactPerson() : donor.getName());
        donation.setContactPhone(request.getContactPhone() != null ? 
                request.getContactPhone() : donor.getPhone());
        donation.setImageUrl(request.getImageUrl());
        donation.setDonor(donor);

        Donation savedDonation = donationDao.save(donation);
        return mapToResponse(savedDonation);
    }

    public List<DonationResponse> getAvailableDonations() {
        List<Donation> donations = donationDao.findAvailableDonations();
        return donations.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<DonationResponse> getAvailableDonationsNearby(Long receiverId, Double radiusKm) {
        User receiver = userDao.findById(receiverId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (receiver.getRole() != UserRole.RECEIVER) {
            throw new UnauthorizedException("Only receivers can view nearby donations");
        }

        Double radius = radiusKm != null ? radiusKm : 5.0; // Default 5km
        List<Donation> donations = donationDao.findAvailableDonationsWithinRadius(
                receiver.getLatitude(),
                receiver.getLongitude(),
                radius
        );

        return donations.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public DonationResponse getDonationById(Long id) {
        Donation donation = donationDao.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Donation not found"));
        return mapToResponse(donation);
    }

    public List<DonationResponse> getDonationsByDonor(Long donorId) {
        List<Donation> donations = donationDao.findByDonorId(donorId);
        return donations.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private DonationResponse mapToResponse(Donation donation) {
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
        response.setPickupInstructions(donation.getPickupInstructions());
        response.setContactPerson(donation.getContactPerson());
        response.setContactPhone(donation.getContactPhone());
        response.setImageUrl(donation.getImageUrl());
        response.setDonorId(donation.getDonor().getId());
        response.setDonorName(donation.getDonor().getName());
        response.setDonorOrganization(donation.getDonor().getOrganizationName());
        response.setCreatedAt(donation.getCreatedAt());

        // Calculate time remaining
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
 // ================= CANCEL DONATION =================

    @Transactional
    public DonationResponse cancelDonation(Long donationId, Long donorId) {
        
        // Find the donation
        Donation donation = donationDao.findById(donationId)
                .orElseThrow(() -> new ResourceNotFoundException("Donation not found with id: " + donationId));
        
        // Check if user owns this donation
        if (!donation.getDonor().getId().equals(donorId)) {
            throw new UnauthorizedException("You can only cancel your own donations");
        }
        
        // Check if donation can be cancelled (only AVAILABLE donations)
        if (donation.getStatus() != DonationStatus.AVAILABLE) {
            throw new IllegalArgumentException("Cannot cancel donation with status: " + donation.getStatus() + 
                    ". Only AVAILABLE donations can be cancelled.");
        }
        
        // Update status to CANCELLED
        donation.setStatus(DonationStatus.CANCELLED);
        Donation savedDonation = donationDao.save(donation);
        
        return mapToResponse(savedDonation);
    }
}