package com.company.certificatemanager.repository;

import com.company.certificatemanager.domain.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {
}

