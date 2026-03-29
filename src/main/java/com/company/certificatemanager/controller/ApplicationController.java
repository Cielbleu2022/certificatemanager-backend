package com.company.certificatemanager.controller;

import java.net.URI;
import java.util.List;
import com.company.certificatemanager.dto.ApplicationRequestDTO;
import com.company.certificatemanager.dto.ApplicationResponseDTO;
import com.company.certificatemanager.service.ApplicationService;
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
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping
    public List<ApplicationResponseDTO> getAll() {
        return applicationService.getAll();
    }

    @GetMapping("/{id}")
    public ApplicationResponseDTO getById(@PathVariable Long id) {
        return applicationService.getById(id);
    }

    @PostMapping
    public ResponseEntity<ApplicationResponseDTO> create(@Valid @RequestBody ApplicationRequestDTO request) {
        ApplicationResponseDTO created = applicationService.create(request);
        return ResponseEntity.created(URI.create("/api/applications/" + created.id())).body(created);
    }

    @PutMapping("/{id}")
    public ApplicationResponseDTO update(@PathVariable Long id, @Valid @RequestBody ApplicationRequestDTO request) {
        return applicationService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        applicationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

