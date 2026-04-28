package com.election.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.election.backend.dto.DashboardStats;
import com.election.backend.dto.StatusUpdateRequest;
import com.election.backend.model.Report;
import com.election.backend.repository.ReportRepository;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin("*")
public class ReportController {

    @Autowired
    private ReportRepository reportRepository;

    @PostMapping("/create")
    public Report createReport(@RequestBody Report report) {
        report.setStatus("PENDING");
        return reportRepository.save(report);
    }

    @GetMapping("/all")
    public List<Report> getAllReports() {
        return reportRepository.findAll();
    }

    @PutMapping("/update-status/{id}")
    public Report updateStatus(@PathVariable Long id,
                               @RequestBody StatusUpdateRequest request) {

        Report report = reportRepository.findById(id).orElseThrow();

        report.setStatus(request.getStatus());

        return reportRepository.save(report);
    }

    @GetMapping("/status/{status}")
    public List<Report> getReportsByStatus(@PathVariable String status) {
        return reportRepository.findByStatus(status);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteReport(@PathVariable Long id) {
        reportRepository.deleteById(id);
        return "Report Deleted Successfully";
    }

    @GetMapping("/dashboard-stats")
    public DashboardStats getDashboardStats() {
        return new DashboardStats(
                reportRepository.count(),
                reportRepository.countByStatus("PENDING"),
                reportRepository.countByStatus("RESOLVED"),
                reportRepository.countByStatus("REJECTED")
        );
    }
}