package com.election.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.election.backend.model.Report;

public interface ReportRepository extends JpaRepository<Report, Long> {

    List<Report> findByStatus(String status);

    long countByStatus(String status);
}