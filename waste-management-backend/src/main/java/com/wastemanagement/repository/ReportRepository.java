package com.wastemanagement.repository;

import com.wastemanagement.entity.Report;
import com.wastemanagement.entity.ReportStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {
    
    // Find reports by status (PENDING, IN_PROGRESS, RESOLVED)
    List<Report> findByStatus(ReportStatus status);
    
    // Find all reports by a specific user
    List<Report> findByUserId(Long userId);
    
    // Find reports by location
    List<Report> findByLocationId(Long locationId);
    
    // Find reports within a date range
    List<Report> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    // Find reports by county (Kenyan context)
    @Query("SELECT r FROM Report r WHERE r.location.county = :county")
    List<Report> findByCounty(@Param("county") String county);
    
    // Find reports by ward (Kenyan context)
    @Query("SELECT r FROM Report r WHERE r.location.ward = :ward")
    List<Report> findByWard(@Param("ward") String ward);
    
    // Count reports by status
    Long countByStatus(ReportStatus status);
    
    // Find recent reports (last N days)
    @Query("SELECT r FROM Report r WHERE r.createdAt >= :date ORDER BY r.createdAt DESC")
    List<Report> findRecentReports(@Param("date") LocalDateTime date);
    
    // Find reports by status and user
    List<Report> findByStatusAndUserId(ReportStatus status, Long userId);
    
    // Check if a report exists by description (avoid duplicates)
    boolean existsByDescriptionAndLocationId(String description, Long locationId);
}
