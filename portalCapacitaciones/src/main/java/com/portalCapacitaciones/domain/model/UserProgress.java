package com.portalCapacitaciones.domain.model;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserProgress {
    private Long id;
    private Long userId;
    private Long courseId;
    private String status;
    private LocalDate completedDate;
}

