package com.company.certificatemanager.service;

import java.util.List;
import com.company.certificatemanager.domain.Application;
import com.company.certificatemanager.dto.ApplicationRequestDTO;
import com.company.certificatemanager.dto.ApplicationResponseDTO;
import com.company.certificatemanager.exception.NotFoundException;
import com.company.certificatemanager.repository.ApplicationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;

    public ApplicationService(ApplicationRepository applicationRepository) {
        this.applicationRepository = applicationRepository;
    }

    @Transactional(readOnly = true)
    public List<ApplicationResponseDTO> getAll() {
        return applicationRepository.findAll().stream()
            .map(a -> new ApplicationResponseDTO(a.getId(), a.getName()))
            .toList();
    }

    @Transactional(readOnly = true)
    public ApplicationResponseDTO getById(Long id) {
        Application app = applicationRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Application not found: " + id));
        return new ApplicationResponseDTO(app.getId(), app.getName());
    }

    @Transactional
    public ApplicationResponseDTO create(ApplicationRequestDTO request) {
        Application app = new Application(request.name());
        Application saved = applicationRepository.save(app);
        return new ApplicationResponseDTO(saved.getId(), saved.getName());
    }

    @Transactional
    public ApplicationResponseDTO update(Long id, ApplicationRequestDTO request) {
        Application app = applicationRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Application not found: " + id));

        app.setName(request.name());
        Application saved = applicationRepository.save(app);
        return new ApplicationResponseDTO(saved.getId(), saved.getName());
    }

    @Transactional
    public void delete(Long id) {
        if (!applicationRepository.existsById(id)) {
            throw new NotFoundException("Application not found: " + id);
        }
        applicationRepository.deleteById(id);
    }
}

