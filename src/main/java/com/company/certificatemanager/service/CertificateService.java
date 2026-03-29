package com.company.certificatemanager.service;

import com.company.certificatemanager.domain.Certificate;
import com.company.certificatemanager.dto.CertificateRequestDTO;
import com.company.certificatemanager.dto.CertificateResponseDTO;
import com.company.certificatemanager.exception.NotFoundException;
import com.company.certificatemanager.repository.CertificateRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;

@Service
@Transactional
public class CertificateService {

    private final CertificateRepository certificateRepository;

    public CertificateService(CertificateRepository certificateRepository) {
        this.certificateRepository = certificateRepository;
    }

    // ==================== DASHBOARD ====================
    public List<CertificateResponseDTO> getDashboard() {
        return certificateRepository.findAll().stream()
                .map(this::toResponseDTO)
                .sorted(Comparator.comparingInt(CertificateResponseDTO::daysUntilExpiration))
                .toList();
    }

    public List<CertificateResponseDTO> getAll() {
        return certificateRepository.findAll().stream()
                .map(this::toResponseDTO)
                .toList();
    }

    // ==================== CRUD ====================
    public CertificateResponseDTO getById(Long id) {
        Certificate cert = certificateRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Certificate not found with id: " + id));
        return toResponseDTO(cert);
    }

    public CertificateResponseDTO create(CertificateRequestDTO request) {
        Certificate certificate = new Certificate(
                request.name(),
                request.startDate(),
                request.endDate(),
                null  // Application sera gérée plus tard
        );

        Certificate saved = certificateRepository.save(certificate);
        return toResponseDTO(saved);
    }

    public CertificateResponseDTO update(Long id, CertificateRequestDTO request) {
        Certificate cert = certificateRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Certificate not found with id: " + id));

        cert.setName(request.name());
        cert.setStartDate(request.startDate());
        cert.setEndDate(request.endDate());

        Certificate saved = certificateRepository.save(cert);
        return toResponseDTO(saved);
    }

    public void delete(Long id) {
        if (!certificateRepository.existsById(id)) {
            throw new NotFoundException("Certificate not found with id: " + id);
        }
        certificateRepository.deleteById(id);
    }

    // ==================== CONVERSION DTO ====================
    private CertificateResponseDTO toResponseDTO(Certificate cert) {
        int days = calculateDaysUntilExpiration(cert.getEndDate());
        String status = determineStatus(days);

        return new CertificateResponseDTO(
            cert.getId(),
            cert.getName(),
            cert.getStartDate(),
            cert.getEndDate(),
            cert.getApplication() != null ? cert.getApplication().getId() : null,
            cert.getApplication() != null ? cert.getApplication().getName() : "N/A",
            days,
            status
        );
    }

    private int calculateDaysUntilExpiration(LocalDate endDate) {
        return (int) ChronoUnit.DAYS.between(LocalDate.now(), endDate);
    }

    private String determineStatus(int days) {
        if (days < 0) return "RED";
        if (days <= 30) return "RED";
        if (days <= 90) return "ORANGE";
        return "GREEN";
    }
}