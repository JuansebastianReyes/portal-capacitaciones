package com.portalCapacitaciones.infrastructure.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CourseRequest {
    @NotBlank
    @Size(max = 100)
    private String title;
    @Size(max = 10000)
    private String description;
    @NotBlank
    @Size(max = 50)
    private String module;
    @Size(max = 200)
    private String badgeUrl;
}

