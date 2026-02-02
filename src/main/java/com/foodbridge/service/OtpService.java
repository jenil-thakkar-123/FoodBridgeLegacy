package com.foodbridge.service;

import com.foodbridge.dao.ClaimDao;
import com.foodbridge.dao.OtpVerificationDao;
import com.foodbridge.dto.request.OtpVerifyRequest;
import com.foodbridge.entity.Claim;
import com.foodbridge.entity.OtpVerification;
import com.foodbridge.entity.enums.ClaimStatus;
import com.foodbridge.exception.ResourceNotFoundException;
import com.foodbridge.exception.UnauthorizedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class OtpService {

    @Autowired
    private OtpVerificationDao otpDao;

    @Autowired
    private ClaimDao claimDao;

    @Value("${otp.expiration.minutes}")
    private int otpExpirationMinutes;

    private static final SecureRandom random = new SecureRandom();

    @Transactional
    public OtpVerification generateOtp(Claim claim) {
        // Delete existing OTP if any
        otpDao.findByClaimId(claim.getId())
                .ifPresent(otp -> otpDao.delete(otp));

        // Generate 6-digit OTP
        String otpCode = String.format("%06d", random.nextInt(999999));

        OtpVerification otp = new OtpVerification();
        otp.setOtpCode(otpCode);
        otp.setClaim(claim);
        otp.setExpiryTime(LocalDateTime.now().plusMinutes(otpExpirationMinutes));
        otp.setIsUsed(false);
        otp.setAttempts(0);
        otp.setMaxAttempts(3);

        return otpDao.save(otp);
    }

    @Transactional
    public boolean verifyOtp(OtpVerifyRequest request) {
        OtpVerification otp = otpDao.findByClaimIdAndIsUsedFalse(request.getClaimId())
                .orElseThrow(() -> new ResourceNotFoundException("No valid OTP found for this claim"));

        // Check if expired
        if (otp.isExpired()) {
            throw new IllegalArgumentException("OTP has expired");
        }

        // Check max attempts
        if (otp.isMaxAttemptsReached()) {
            throw new IllegalArgumentException("Maximum OTP verification attempts exceeded");
        }

        // Increment attempts
        otp.setAttempts(otp.getAttempts() + 1);

        // Verify OTP
        if (!otp.getOtpCode().equals(request.getOtp())) {
            otpDao.save(otp);
            int remaining = otp.getMaxAttempts() - otp.getAttempts();
            throw new IllegalArgumentException("Invalid OTP. " + remaining + " attempts remaining");
        }

        // OTP is valid - mark as used
        otp.setIsUsed(true);
        otp.setUsedAt(LocalDateTime.now());
        otpDao.save(otp);

        // Update claim status
        Claim claim = otp.getClaim();
        claim.setStatus(ClaimStatus.VERIFIED);
        claim.setVerifiedAt(LocalDateTime.now());
        claimDao.save(claim);

        return true;
    }
}