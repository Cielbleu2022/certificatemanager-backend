package com.company.certificatemanager.repository;

import com.company.certificatemanager.domain.Application;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
}

