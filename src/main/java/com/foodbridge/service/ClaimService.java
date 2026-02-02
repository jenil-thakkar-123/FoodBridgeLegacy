package com.foodbridge.service;

import com.foodbridge.dao.ClaimDao;
import com.foodbridge.dao.DonationDao;
import com.foodbridge.dao.UserDao;
import com.foodbridge.dto.request.ClaimRequest;
import com.foodbridge.dto.response.ClaimResponse;
import com.foodbridge.dto.response.DonationResponse;
import com.foodbridge.entity.Claim;
import com.foodbridge.entity.Donation;
import com.foodbridge.entity.OtpVerification;
import com.foodbridge.entity.User;
import com.foodbridge.entity.enums.ClaimStatus;
import com.foodbridge.entity.enums.DonationStatus;
import com.foodbridge.entity.enums.UserRole;
import com.foodbridge.exception.ConcurrencyException;
import com.foodbridge.exception.ResourceNotFoundException;
import com.foodbridge.exception.UnauthorizedException;
import jakarta.persistence.OptimisticLockException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClaimService {

    @Autowired
    private ClaimDao claimDao;

    @Autowired
    private DonationDao donationDao;

    @Autowired
    private UserDao userDao;

    @Autowired
    private OtpService otpService;

    @Autowired
    private DonationService donationService;

    @Transactional
    public ClaimResponse claimDonation(ClaimRequest request, Long receiverId) {
        User receiver = userDao.findById(receiverId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (receiver.getRole() != UserRole.RECEIVER) {
            throw new UnauthorizedException("Only receivers can claim donations");
        }

        try {
            // Use optimistic locking
            Donation donation = donationDao.findByIdWithLock(request.getDonationId())
                    .orElseThrow(() -> new ResourceNotFoundException("Donation not found"));

            // Validate donation is available
            if (donation.getStatus() != DonationStatus.AVAILABLE) {
                throw new ConcurrencyException("Donation is no longer available");
            }

            // Check if already claimed
            if (claimDao.existsByDonationIdAndStatusNot(donation.getId(), ClaimStatus.CANCELLED)) {
                throw new ConcurrencyException("This donation has already been claimed");
            }

            // Update donation status
            donation.setStatus(DonationStatus.CLAIMED);
            donationDao.save(donation);

            // Create claim
            Claim claim = new Claim();
            claim.setDonation(donation);
            claim.setReceiver(receiver);
            claim.setStatus(ClaimStatus.PENDING);
            claim.setPickupDeadline(donation.getExpiryTime());
            claim.setNotes(request.getNotes());

            Claim savedClaim = claimDao.save(claim);

            // Generate OTP
            OtpVerification otp = otpService.generateOtp(savedClaim);

            return mapToResponse(savedClaim, otp);

        } catch (OptimisticLockException e) {
            throw new ConcurrencyException("This donation was just claimed by another organization");
        }
    }

    public List<ClaimResponse> getClaimsByReceiver(Long receiverId) {
        List<Claim> claims = claimDao.findByReceiverId(receiverId);
        return claims.stream()
                .map(claim -> mapToResponse(claim, null))
                .collect(Collectors.toList());
    }

    public ClaimResponse getClaimById(Long claimId) {
        Claim claim = claimDao.findById(claimId)
                .orElseThrow(() -> new ResourceNotFoundException("Claim not found"));
        return mapToResponse(claim, null);
    }

    private ClaimResponse mapToResponse(Claim claim, OtpVerification otp) {
        ClaimResponse response = new ClaimResponse();
        response.setId(claim.getId());
        response.setStatus(claim.getStatus());
        response.setClaimedAt(claim.getClaimedAt());
        response.setPickupDeadline(claim.getPickupDeadline());
        response.setNotes(claim.getNotes());
        response.setReceiverId(claim.getReceiver().getId());
        response.setReceiverName(claim.getReceiver().getName());
        response.setReceiverOrganization(claim.getReceiver().getOrganizationName());
        response.setReceiverPhone(claim.getReceiver().getPhone());

        // Add OTP if provided
        if (otp != null) {
            response.setOtp(otp.getOtpCode());
            response.setOtpExpiryTime(otp.getExpiryTime());
        }

        // Add donation details
        DonationResponse donationResponse = new DonationResponse();
        Donation donation = claim.getDonation();
        donationResponse.setId(donation.getId());
        donationResponse.setTitle(donation.getTitle());
        donationResponse.setPickupAddress(donation.getPickupAddress());
        donationResponse.setContactPerson(donation.getContactPerson());
        donationResponse.setContactPhone(donation.getContactPhone());
        response.setDonation(donationResponse);

        return response;
    }
 // ================= CANCEL CLAIM =================

    @Transactional
    public ClaimResponse cancelClaim(Long claimId, Long receiverId) {
        
        // Find the claim
        Claim claim = claimDao.findById(claimId)
                .orElseThrow(() -> new ResourceNotFoundException("Claim not found with id: " + claimId));
        
        // Check if user owns this claim
        if (!claim.getReceiver().getId().equals(receiverId)) {
            throw new UnauthorizedException("You can only cancel your own claims");
        }
        
        // Check if claim can be cancelled (only PENDING claims)
        if (claim.getStatus() != ClaimStatus.PENDING) {
            throw new IllegalArgumentException("Cannot cancel claim with status: " + claim.getStatus() + 
                    ". Only PENDING claims can be cancelled.");
        }
        
        // Update claim status to CANCELLED
        claim.setStatus(ClaimStatus.CANCELLED);
        Claim savedClaim = claimDao.save(claim);
        
        // Make donation AVAILABLE again
        Donation donation = claim.getDonation();
        donation.setStatus(DonationStatus.AVAILABLE);
        donationDao.save(donation);
        
        return mapToResponse(savedClaim, null);
    }
}