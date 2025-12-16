package com.wastemanagement.service;

import com.wastemanagement.dto.ReportDTO;
import com.wastemanagement.dto.ReportResponseDTO;
import com.wastemanagement.entity.Location;
import com.wastemanagement.entity.Report;
import com.wastemanagement.entity.ReportStatus;
import com.wastemanagement.entity.User;
import com.wastemanagement.exception.BadRequestException;
import com.wastemanagement.exception.ResourceNotFoundException;
import com.wastemanagement.repository.LocationRepository;
import com.wastemanagement.repository.ReportRepository;
import com.wastemanagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ReportServiceImpl implements ReportService {

    @Autowired
    private ReportRepository reportRepository;

    @Autowired
    private LocationRepository locationRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public ReportResponseDTO createReport(ReportDTO reportDTO) {
        // Validate input
        validateReportDTO(reportDTO);

        // Find or create location
        Location location = findOrCreateLocation(reportDTO);

        // Find or create user
        User user = findOrCreateUser(reportDTO);

        // Check for duplicate reports
        if (reportRepository.existsByDescriptionAndLocationId(
                reportDTO.getDescription(), location.getId())) {
            throw new BadRequestException(
                    "A similar report already exists at this location");
        }

        // Create new report
        Report report = new Report();
        report.setDescription(reportDTO.getDescription());
        report.setImageUrl(reportDTO.getImageUrl());
        report.setStatus(ReportStatus.PENDING);
        report.setLocation(location);
        report.setUser(user);
        report.setCreatedAt(LocalDateTime.now());
        report.setUpdatedAt(LocalDateTime.now());

        // Save to database
        Report savedReport = reportRepository.save(report);

        // Convert to DTO and return
        return mapToResponseDTO(savedReport);
    }

    // Implement the missing method required by the interface
    @Override
    public ReportResponseDTO submitReport(ReportDTO reportDTO) {
        return createReport(reportDTO);
    }

    @Override
    public List<ReportResponseDTO> getPendingReports() {
        List<Report> reports = reportRepository.findByStatus(ReportStatus.PENDING);
        return reports.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ReportResponseDTO getReportById(Long id) {
        Report report = reportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Report", "id", id));
        return mapToResponseDTO(report);
    }

    @Override
    public List<ReportResponseDTO> getAllReports() {
        List<Report> reports = reportRepository.findAll();
        return reports.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ReportResponseDTO updateReportStatus(Long id, ReportStatus status) {
        Report report = reportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Report", "id", id));

        report.setStatus(status);
        report.setUpdatedAt(LocalDateTime.now());

        Report updatedReport = reportRepository.save(report);
        return mapToResponseDTO(updatedReport);
    }

    @Override
    public List<ReportResponseDTO> getReportsByUserId(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        List<Report> reports = reportRepository.findByUserId(userId);
        return reports.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReportResponseDTO> getReportsByCounty(String county) {
        if (county == null || county.trim().isEmpty()) {
            throw new BadRequestException("County name cannot be empty");
        }

        List<Report> reports = reportRepository.findByCounty(county);
        return reports.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReportResponseDTO> getReportsByStatus(ReportStatus status) {
        List<Report> reports = reportRepository.findByStatus(status);
        return reports.stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteReport(Long id) {
        Report report = reportRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Report", "id", id));
        reportRepository.delete(report);
    }

    @Override
    public Long getReportCountByStatus(ReportStatus status) {
        return reportRepository.countByStatus(status);
    }

    @Override
    public ReportResponseDTO updateStatus(Long id, ReportStatus status) {
        // Delegate to the existing implementation
        return updateReportStatus(id, status);
    }

    private void validateReportDTO(ReportDTO reportDTO) {
        if (reportDTO.getLatitude() < -90 || reportDTO.getLatitude() > 90) {
            throw new BadRequestException(
                    "Invalid latitude. Must be between -90 and 90");
        }

        if (reportDTO.getLongitude() < -180 || reportDTO.getLongitude() > 180) {
            throw new BadRequestException(
                    "Invalid longitude. Must be between -180 and 180");
        }

        if (reportDTO.getUserPhone() != null &&
                !reportDTO.getUserPhone().matches("^\\+254[0-9]{9}$")) {
            throw new BadRequestException(
                    "Invalid Kenyan phone number. Format: +254XXXXXXXXX");
        }
    }

    private Location findOrCreateLocation(ReportDTO reportDTO) {
        return locationRepository
                .findByLatitudeAndLongitude(
                        reportDTO.getLatitude(),
                        reportDTO.getLongitude())
                .orElseGet(() -> {
                    Location location = new Location();
                    location.setLatitude(reportDTO.getLatitude());
                    location.setLongitude(reportDTO.getLongitude());
                    location.setAddress(reportDTO.getAddress());
                    location.setCounty(reportDTO.getCounty());
                    location.setWard(reportDTO.getWard());
                    return locationRepository.save(location);
                });
    }

    private User findOrCreateUser(ReportDTO reportDTO) {
        return userRepository.findByEmail(reportDTO.getUserEmail())
                .orElseGet(() -> {
                    if (userRepository.existsByEmail(reportDTO.getUserEmail())) {
                        throw new BadRequestException("Email already in use");
                    }

                    User user = new User();
                    user.setName(reportDTO.getUserName());
                    user.setEmail(reportDTO.getUserEmail());
                    user.setPhoneNumber(reportDTO.getUserPhone());
                    return userRepository.save(user);
                });
    }

    private ReportResponseDTO mapToResponseDTO(Report report) {
        ReportResponseDTO dto = new ReportResponseDTO();
        dto.setId(report.getId());
        dto.setDescription(report.getDescription());
        dto.setImageUrl(report.getImageUrl());
        dto.setStatus(report.getStatus().toString());
        dto.setCreatedAt(report.getCreatedAt());
        dto.setUpdatedAt(report.getUpdatedAt());

        Location location = report.getLocation();
        ReportResponseDTO.LocationDTO locationDTO = new ReportResponseDTO.LocationDTO(
                location.getId(),
                location.getLatitude(),
                location.getLongitude(),
                location.getAddress(),
                location.getCounty(),
                location.getWard()
        );
        dto.setLocation(locationDTO);

        User user = report.getUser();
        ReportResponseDTO.UserDTO userDTO = new ReportResponseDTO.UserDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPhoneNumber()
        );
        dto.setUser(userDTO);

        return dto;
    }
}
