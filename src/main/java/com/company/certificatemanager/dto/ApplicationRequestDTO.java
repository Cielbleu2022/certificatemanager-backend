package com.company.certificatemanager.dto;

import jakarta.validation.constraints.NotBlank;

public record ApplicationRequestDTO(@NotBlank String name) {
}

