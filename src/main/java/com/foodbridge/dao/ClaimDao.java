package com.foodbridge.dao;

import com.foodbridge.entity.Claim;
import com.foodbridge.entity.enums.ClaimStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class ClaimDao {

    @PersistenceContext
    private EntityManager entityManager;

    // ============ Save Claim ============
    public Claim save(Claim claim) {
        if (claim.getId() == null) {
            entityManager.persist(claim);
            return claim;
        } else {
            return entityManager.merge(claim);
        }
    }

    // ============ Find by Receiver ID and Status ============
    public List<Claim> findByReceiverIdAndStatus(Long receiverId, ClaimStatus status) {
        TypedQuery<Claim> query = entityManager.createQuery(
            "SELECT c FROM Claim c WHERE c.receiver.id = :receiverId AND c.status = :status ORDER BY c.createdAt DESC", 
            Claim.class);
        query.setParameter("receiverId", receiverId);
        query.setParameter("status", status);
        return query.getResultList();
    }

    // ============ Check if Donation Already Claimed ============
    public boolean existsByDonationIdAndStatusNot(Long donationId, ClaimStatus status) {
        TypedQuery<Long> query = entityManager.createQuery(
            "SELECT COUNT(c) FROM Claim c WHERE c.donation.id = :donationId AND c.status != :status", 
            Long.class);
        query.setParameter("donationId", donationId);
        query.setParameter("status", status);
        return query.getSingleResult() > 0;
    }

    // ============ Find All Claims ============
    public List<Claim> findAll() {
        TypedQuery<Claim> query = entityManager.createQuery(
            "SELECT c FROM Claim c JOIN FETCH c.donation JOIN FETCH c.receiver ORDER BY c.createdAt DESC", Claim.class);
        return query.getResultList();
    }
    // ============ Find by Status ============
    public List<Claim> findByStatus(ClaimStatus status) {
        TypedQuery<Claim> query = entityManager.createQuery(
            "SELECT c FROM Claim c WHERE c.status = :status ORDER BY c.createdAt DESC", 
            Claim.class);
        query.setParameter("status", status);
        return query.getResultList();
    }

    // ============ Find Expired Claims (For Scheduler) ============
    public List<Claim> findExpiredClaims() {
        TypedQuery<Claim> query = entityManager.createQuery(
            "SELECT c FROM Claim c WHERE c.status = :status AND c.pickupDeadline < :now", 
            Claim.class);
        query.setParameter("status", ClaimStatus.PENDING);
        query.setParameter("now", LocalDateTime.now());
        return query.getResultList();
    }

    // ============ Mark Expired Claims (Bulk Update) ============
    public int markExpiredClaims() {
        return entityManager.createQuery(
            "UPDATE Claim c SET c.status = :expiredStatus WHERE c.status = :pendingStatus AND c.pickupDeadline < :now")
            .setParameter("expiredStatus", ClaimStatus.EXPIRED)
            .setParameter("pendingStatus", ClaimStatus.PENDING)
            .setParameter("now", LocalDateTime.now())
            .executeUpdate();
    }

    // ============ Count by Receiver and Status ============
    public Long countByReceiverIdAndStatus(Long receiverId, ClaimStatus status) {
        TypedQuery<Long> query = entityManager.createQuery(
            "SELECT COUNT(c) FROM Claim c WHERE c.receiver.id = :receiverId AND c.status = :status", 
            Long.class);
        query.setParameter("receiverId", receiverId);
        query.setParameter("status", status);
        return query.getSingleResult();
    }

    // ============ Delete Claim ============
    public void delete(Claim claim) {
        entityManager.remove(entityManager.contains(claim) ? claim : entityManager.merge(claim));
    }
    public List<Claim> findByReceiverId(Long receiverId) {
        TypedQuery<Claim> query = entityManager.createQuery(
            "SELECT c FROM Claim c JOIN FETCH c.donation JOIN FETCH c.receiver WHERE c.receiver.id = :receiverId ORDER BY c.createdAt DESC", 
            Claim.class);
        query.setParameter("receiverId", receiverId);
        return query.getResultList();
    }

    public Optional<Claim> findById(Long id) {
        try {
            TypedQuery<Claim> query = entityManager.createQuery(
                "SELECT c FROM Claim c JOIN FETCH c.donation JOIN FETCH c.receiver WHERE c.id = :id",
                Claim.class);
            query.setParameter("id", id);
            return Optional.of(query.getSingleResult());
        } catch (Exception e) {
            return Optional.empty();
        }
    }


    public Optional<Claim> findByDonationId(Long donationId) {
        try {
            TypedQuery<Claim> query = entityManager.createQuery(
                "SELECT c FROM Claim c JOIN FETCH c.donation JOIN FETCH c.receiver WHERE c.donation.id = :donationId", 
                Claim.class);
            query.setParameter("donationId", donationId);
            return Optional.of(query.getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }
}