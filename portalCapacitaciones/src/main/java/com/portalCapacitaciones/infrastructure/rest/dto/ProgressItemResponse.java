package com.portalCapacitaciones.infrastructure.rest.dto;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProgressItemResponse {
    private Long id;
    private Long userId;
    private Long courseId;
    private String status;
    private LocalDate completedDate;
    private String courseTitle;
    private String courseModule;
    private String courseDescription;
    private String badgeUrl;
}

