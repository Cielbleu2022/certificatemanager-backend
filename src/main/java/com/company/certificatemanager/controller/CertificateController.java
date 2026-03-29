package com.company.certificatemanager.controller;

import java.net.URI;
import java.util.List;
import com.company.certificatemanager.dto.CertificateRequestDTO;
import com.company.certificatemanager.dto.CertificateResponseDTO;
import com.company.certificatemanager.service.CertificateService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/certificates")
public class CertificateController {

    private final CertificateService certificateService;

    public CertificateController(CertificateService certificateService) {
        this.certificateService = certificateService;
    }

    @GetMapping
    public List<CertificateResponseDTO> getAll() {
        return certificateService.getAll();
    }

    @GetMapping("/{id}")
    public CertificateResponseDTO getById(@PathVariable Long id) {
        return certificateService.getById(id);
    }

    @PostMapping
    public ResponseEntity<CertificateResponseDTO> create(@Valid @RequestBody CertificateRequestDTO request) {
        CertificateResponseDTO created = certificateService.create(request);
        return ResponseEntity.created(URI.create("/api/certificates/" + created.id())).body(created);
    }

    @PutMapping("/{id}")
    public CertificateResponseDTO update(@PathVariable Long id, @Valid @RequestBody CertificateRequestDTO request) {
        return certificateService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        certificateService.delete(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/dashboard")
    public List<CertificateResponseDTO> getDashboard() {
    return certificateService.getDashboard();
    }
}

