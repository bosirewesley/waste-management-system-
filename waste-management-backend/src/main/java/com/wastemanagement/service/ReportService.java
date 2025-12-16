package com.wastemanagement.service;

import com.wastemanagement.dto.ReportDTO;
import com.wastemanagement.dto.ReportResponseDTO;
import com.wastemanagement.entity.ReportStatus;

import java.util.List;

public interface ReportService {
    
    // Create a new report
    ReportResponseDTO createReport(ReportDTO reportDTO);
    
    // Get all pending reports
    List<ReportResponseDTO> getPendingReports();
    
    // Get report by ID
    ReportResponseDTO getReportById(Long id);

    ReportResponseDTO updateStatus(Long id, ReportStatus status);

    // Get all reports
    List<ReportResponseDTO> getAllReports();
    
    // Update report status
    ReportResponseDTO updateReportStatus(Long id, ReportStatus status);
    
    // Get reports by user
    List<ReportResponseDTO> getReportsByUserId(Long userId);
    
    // Get reports by county (Kenyan context)
    List<ReportResponseDTO> getReportsByCounty(String county);
    
    // Get reports by status
    List<ReportResponseDTO> getReportsByStatus(ReportStatus status);
    
    // Delete report
    void deleteReport(Long id);
    
    // Get report count by status
    Long getReportCountByStatus(ReportStatus status);

    ReportResponseDTO submitReport(ReportDTO reportDTO);
}
