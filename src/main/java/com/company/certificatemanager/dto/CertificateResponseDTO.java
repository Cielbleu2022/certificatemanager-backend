package com.company.certificatemanager.dto;

import java.time.LocalDate;

public record CertificateResponseDTO(
    Long id,
    String name,
    LocalDate startDate,
    LocalDate endDate,
    Long applicationId,
    String applicationName,
    int daysUntilExpiration,   // nouveau
    String status              // nouveau : "GREEN", "ORANGE", "RED"
) {
}
