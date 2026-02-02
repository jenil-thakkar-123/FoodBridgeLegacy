package com.foodbridge.dao;

import com.foodbridge.entity.OtpVerification;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class OtpVerificationDao {

    @PersistenceContext
    private EntityManager entityManager;

    // ============ Save OTP ============
    public OtpVerification save(OtpVerification otp) {
        if (otp.getId() == null) {
            entityManager.persist(otp);
            return otp;
        } else {
            return entityManager.merge(otp);
        }
    }

    // ============ Find by ID ============
    public Optional<OtpVerification> findById(Long id) {
        OtpVerification otp = entityManager.find(OtpVerification.class, id);
        return Optional.ofNullable(otp);
    }

    // ============ Find by Claim ID ============
    public Optional<OtpVerification> findByClaimId(Long claimId) {
        try {
            TypedQuery<OtpVerification> query = entityManager.createQuery(
                "SELECT o FROM OtpVerification o WHERE o.claim.id = :claimId", 
                OtpVerification.class);
            query.setParameter("claimId", claimId);
            return Optional.of(query.getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    // ============ Find Unused OTP by Claim ID ============
    public Optional<OtpVerification> findByClaimIdAndIsUsedFalse(Long claimId) {
        try {
            TypedQuery<OtpVerification> query = entityManager.createQuery(
                "SELECT o FROM OtpVerification o WHERE o.claim.id = :claimId AND o.isUsed = false", 
                OtpVerification.class);
            query.setParameter("claimId", claimId);
            return Optional.of(query.getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    // ============ Delete OTP ============
    public void delete(OtpVerification otp) {
        entityManager.remove(entityManager.contains(otp) ? otp : entityManager.merge(otp));
    }

    // ============ Delete by Claim ID ============
    public void deleteByClaimId(Long claimId) {
        entityManager.createQuery("DELETE FROM OtpVerification o WHERE o.claim.id = :claimId")
            .setParameter("claimId", claimId)
            .executeUpdate();
    }
}