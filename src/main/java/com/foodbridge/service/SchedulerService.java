package com.foodbridge.service;

import com.foodbridge.dao.ClaimDao;
import com.foodbridge.dao.DonationDao;
import com.foodbridge.entity.Claim;
import com.foodbridge.entity.Donation;
import com.foodbridge.entity.enums.ClaimStatus;
import com.foodbridge.entity.enums.DonationStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Background scheduler to:
 *  - Expire old donations
 *  - Expire old claims
 *
 * Uses @Scheduled to run every few minutes.
 */
@Service
public class SchedulerService {

    @Autowired
    private DonationDao donationDao;

    @Autowired
    private ClaimDao claimDao;

    /**
     * Run every 5 minutes.
     * cron = "0 0/5 * * * *" means:
     *   second=0, every 5 minutes, every hour, every day...
     */
    @Scheduled(cron = "0 0/5 * * * *")
    //@Scheduled(cron = "0/30 * * * * *")
    @Transactional
    public void expireOldDonationsAndClaims() {
        LocalDateTime now = LocalDateTime.now();
        System.out.println(">>> Scheduler running at: " + now);

        // EXPIRE AVAILABLE DONATIONS PAST EXPIRY TIME
        List<Donation> expiredDonations = donationDao.findExpiredDonations();
        for (Donation d : expiredDonations) {
            d.setStatus(DonationStatus.EXPIRED);
            donationDao.save(d);
        }
        System.out.println(">>> Expired donations count: " + expiredDonations.size());

        // EXPIRE PENDING CLAIMS PAST PICKUP DEADLINE
        List<Claim> expiredClaims = claimDao.findExpiredClaims();
        for (Claim c : expiredClaims) {
            c.setStatus(ClaimStatus.EXPIRED);
            claimDao.save(c);

            // Optionally, make donation AVAILABLE again if claim expired:
            Donation donation = c.getDonation();
            if (donation.getStatus() == DonationStatus.CLAIMED) {
                donation.setStatus(DonationStatus.AVAILABLE);
                donationDao.save(donation);
            }
        }
        System.out.println(">>> Expired claims count: " + expiredClaims.size());
    }
}