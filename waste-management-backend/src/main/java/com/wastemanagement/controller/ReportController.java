// java
package com.wastemanagement.controller;

import com.wastemanagement.entity.ReportStatus;
import com.wastemanagement.service.ReportService;
import com.wastemanagement.dto.ReportDTO;
import com.wastemanagement.dto.ReportResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/report")
@CrossOrigin(origins = "*")
public class ReportController {

    private final ReportService reportService;

    @Autowired
    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    // POST /api/report/submit
    @PostMapping("/submit")
    public ResponseEntity<ReportResponseDTO> submitReport(@RequestBody ReportDTO reportDTO) {
        ReportResponseDTO created = reportService.submitReport(reportDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // GET /api/report/pending
    @GetMapping("/pending")
    public ResponseEntity<List<ReportResponseDTO>> getPendingReports() {
        List<ReportResponseDTO> list = reportService.getPendingReports();
        return ResponseEntity.ok(list);
    }

    // PUT /api/report/{id}/status
    @PutMapping("/{id}/status")
    public ResponseEntity<ReportResponseDTO> updateStatus(
            @PathVariable Long id,
            @RequestParam ReportStatus status) {
        ReportResponseDTO updated = reportService.updateStatus(id, status);
        return ResponseEntity.ok(updated);
    }

    // GET /api/report/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ReportResponseDTO> getReport(@PathVariable Long id) {
        ReportResponseDTO dto = reportService.getReportById(id);
        return ResponseEntity.ok(dto);
    }

    // DELETE /api/report/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReport(@PathVariable Long id) {
        reportService.deleteReport(id);
        return ResponseEntity.noContent().build();
    }
}
