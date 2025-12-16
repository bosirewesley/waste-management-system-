package com.wastemanagement.repository;

import com.wastemanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Find user by email
    Optional<User> findByEmail(String email);
    
    // Find user by phone number
    Optional<User> findByPhoneNumber(String phoneNumber);
    
    // Find user by name
    List<User> findByName(String name);
    
    // Check if email exists
    boolean existsByEmail(String email);
    
    // Check if phone number exists
    boolean existsByPhoneNumber(String phoneNumber);
    
    // Find users by name containing (search functionality)
    List<User> findByNameContainingIgnoreCase(String name);
    
    // Find users who have submitted reports
    @Query("SELECT DISTINCT r.user FROM Report r")
    List<User> findUsersWithReports();
    
    // Count total active users (users with at least one report)
    @Query("SELECT COUNT(DISTINCT r.user) FROM Report r")
    Long countActiveUsers();
}