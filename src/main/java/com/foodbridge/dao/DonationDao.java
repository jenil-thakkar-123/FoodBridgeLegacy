package com.foodbridge.dao;

import com.foodbridge.entity.Donation;
import com.foodbridge.entity.enums.DonationStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class DonationDao {

    @PersistenceContext
    private EntityManager entityManager;

    // ============ Save Donation ============
    public Donation save(Donation donation) {
        if (donation.getId() == null) {
            entityManager.persist(donation);
            return donation;
        } else {
            return entityManager.merge(donation);
        }
    }

    // ============ Find by ID ============
    public Optional<Donation> findById(Long id) {
        try {
            TypedQuery<Donation> query = entityManager.createQuery(
                "SELECT d FROM Donation d JOIN FETCH d.donor WHERE d.id = :id",
                Donation.class);
            query.setParameter("id", id);
            return Optional.of(query.getSingleResult());
        } catch (Exception e) {
            return Optional.empty();
        }
    }
    // ============ Find by ID with Lock (For Concurrency Control) ============
    public Optional<Donation> findByIdWithLock(Long id) {
        Donation donation = entityManager.find(Donation.class, id, LockModeType.OPTIMISTIC);
        return Optional.ofNullable(donation);
    }

    // ============ Find All Donations ============
    public List<Donation> findAll() {
        TypedQuery<Donation> query = entityManager.createQuery(
            "SELECT d FROM Donation d JOIN FETCH d.donor ORDER BY d.createdAt DESC", Donation.class);
        return query.getResultList();
    }

    // ============ Find by Donor ID ============
    public List<Donation> findByDonorId(Long donorId) {
        TypedQuery<Donation> query = entityManager.createQuery(
            "SELECT d FROM Donation d JOIN FETCH d.donor WHERE d.donor.id = :donorId ORDER BY d.createdAt DESC", 
            Donation.class);
        query.setParameter("donorId", donorId);
        return query.getResultList();
    }

    // ============ Find by Status ============
    public List<Donation> findByStatus(DonationStatus status) {
        TypedQuery<Donation> query = entityManager.createQuery(
            "SELECT d FROM Donation d WHERE d.status = :status ORDER BY d.createdAt DESC", 
            Donation.class);
        query.setParameter("status", status);
        return query.getResultList();
    }

    // ============ Find Available Donations ============
    public List<Donation> findAvailableDonations() {
        TypedQuery<Donation> query = entityManager.createQuery(
            "SELECT d FROM Donation d JOIN FETCH d.donor WHERE d.status = :status AND d.expiryTime > :now ORDER BY d.createdAt DESC", 
            Donation.class);
        query.setParameter("status", DonationStatus.AVAILABLE);
        query.setParameter("now", LocalDateTime.now());
        return query.getResultList();
    }

    // ============ Find Available Donations Within Radius ============
    public List<Donation> findAvailableDonationsWithinRadius(Double latitude, Double longitude, Double radiusKm) {
        String jpql = """
            SELECT d FROM Donation d JOIN FETCH d.donor
            WHERE d.status = :status 
            AND d.expiryTime > :now
            AND (6371 * acos(
                cos(radians(:lat)) * cos(radians(d.latitude)) * 
                cos(radians(d.longitude) - radians(:lng)) + 
                sin(radians(:lat)) * sin(radians(d.latitude))
            )) <= :radius
            ORDER BY d.createdAt DESC
            """;
        
        TypedQuery<Donation> query = entityManager.createQuery(jpql, Donation.class);
        query.setParameter("status", DonationStatus.AVAILABLE);
        query.setParameter("now", LocalDateTime.now());
        query.setParameter("lat", latitude);
        query.setParameter("lng", longitude);
        query.setParameter("radius", radiusKm);
        
        return query.getResultList();
    }

    // ============ Find Expired Donations (For Scheduler) ============
    public List<Donation> findExpiredDonations() {
        TypedQuery<Donation> query = entityManager.createQuery(
            "SELECT d FROM Donation d WHERE d.status = :status AND d.expiryTime < :now", 
            Donation.class);
        query.setParameter("status", DonationStatus.AVAILABLE);
        query.setParameter("now", LocalDateTime.now());
        return query.getResultList();
    }

    // ============ Mark Expired Donations (Bulk Update) ============
    public int markExpiredDonations() {
        return entityManager.createQuery(
            "UPDATE Donation d SET d.status = :expiredStatus WHERE d.status = :availableStatus AND d.expiryTime < :now")
            .setParameter("expiredStatus", DonationStatus.EXPIRED)
            .setParameter("availableStatus", DonationStatus.AVAILABLE)
            .setParameter("now", LocalDateTime.now())
            .executeUpdate();
    }

    // ============ Count by Donor ============
    public Long countByDonorId(Long donorId) {
        TypedQuery<Long> query = entityManager.createQuery(
            "SELECT COUNT(d) FROM Donation d WHERE d.donor.id = :donorId", Long.class);
        query.setParameter("donorId", donorId);
        return query.getSingleResult();
    }

    // ============ Count by Donor and Status ============
    public Long countByDonorIdAndStatus(Long donorId, DonationStatus status) {
        TypedQuery<Long> query = entityManager.createQuery(
            "SELECT COUNT(d) FROM Donation d WHERE d.donor.id = :donorId AND d.status = :status", 
            Long.class);
        query.setParameter("donorId", donorId);
        query.setParameter("status", status);
        return query.getSingleResult();
    }

    // ============ Delete Donation ============
    public void delete(Donation donation) {
        entityManager.remove(entityManager.contains(donation) ? donation : entityManager.merge(donation));
    }
}