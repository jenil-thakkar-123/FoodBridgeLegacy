package com.foodbridge.dao;

import com.foodbridge.entity.User;
import com.foodbridge.entity.enums.UserRole;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class UserDao {

    @PersistenceContext
    private EntityManager entityManager;

    // ============ Save User ============
    public User save(User user) {
        if (user.getId() == null) {
            entityManager.persist(user);
            return user;
        } else {
            return entityManager.merge(user);
        }
    }

    // ============ Find by ID ============
    public Optional<User> findById(Long id) {
        User user = entityManager.find(User.class, id);
        return Optional.ofNullable(user);
    }

    // ============ Find by Email ============
    public Optional<User> findByEmail(String email) {
        try {
            TypedQuery<User> query = entityManager.createQuery(
                "SELECT u FROM User u WHERE u.email = :email", User.class);
            query.setParameter("email", email);
            return Optional.of(query.getSingleResult());
        } catch (NoResultException e) {
            return Optional.empty();
        }
    }

    // ============ Check if Email Exists ============
    public boolean existsByEmail(String email) {
        TypedQuery<Long> query = entityManager.createQuery(
            "SELECT COUNT(u) FROM User u WHERE u.email = :email", Long.class);
        query.setParameter("email", email);
        return query.getSingleResult() > 0;
    }

    // ============ Find All Users ============
    public List<User> findAll() {
        TypedQuery<User> query = entityManager.createQuery(
            "SELECT u FROM User u", User.class);
        return query.getResultList();
    }

    // ============ Find by Role ============
    public List<User> findByRole(UserRole role) {
        TypedQuery<User> query = entityManager.createQuery(
            "SELECT u FROM User u WHERE u.role = :role", User.class);
        query.setParameter("role", role);
        return query.getResultList();
    }

    // ============ Find Active Users by Role ============
    public List<User> findByRoleAndActive(UserRole role) {
        TypedQuery<User> query = entityManager.createQuery(
            "SELECT u FROM User u WHERE u.role = :role AND u.isActive = true", User.class);
        query.setParameter("role", role);
        return query.getResultList();
    }

    // ============ Find Receivers Within Radius (Haversine Formula) ============
    public List<User> findReceiversWithinRadius(Double latitude, Double longitude, Double radiusKm) {
        String jpql = """
            SELECT u FROM User u 
            WHERE u.role = :role 
            AND u.isActive = true 
            AND (6371 * acos(
                cos(radians(:lat)) * cos(radians(u.latitude)) * 
                cos(radians(u.longitude) - radians(:lng)) + 
                sin(radians(:lat)) * sin(radians(u.latitude))
            )) <= :radius
            """;
        
        TypedQuery<User> query = entityManager.createQuery(jpql, User.class);
        query.setParameter("role", UserRole.RECEIVER);
        query.setParameter("lat", latitude);
        query.setParameter("lng", longitude);
        query.setParameter("radius", radiusKm);
        
        return query.getResultList();
    }

    // ============ Delete User ============
    public void delete(User user) {
        entityManager.remove(entityManager.contains(user) ? user : entityManager.merge(user));
    }

    // ============ Delete by ID ============
    public void deleteById(Long id) {
        findById(id).ifPresent(this::delete);
    }
}