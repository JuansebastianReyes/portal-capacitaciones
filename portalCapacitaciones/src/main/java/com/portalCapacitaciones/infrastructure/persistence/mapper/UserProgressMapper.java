package com.portalCapacitaciones.infrastructure.persistence.mapper;

import com.portalCapacitaciones.domain.model.UserProgress;
import com.portalCapacitaciones.infrastructure.persistence.entity.UserProgressEntity;

public class UserProgressMapper {
    public static UserProgress toDomain(UserProgressEntity e) {
        return UserProgress.builder()
                .id(e.getId())
                .userId(e.getUserId())
                .courseId(e.getCourseId())
                .status(e.getStatus())
                .completedDate(e.getCompletedDate())
                .build();
    }

    public static UserProgressEntity toEntity(UserProgress p) {
        UserProgressEntity e = new UserProgressEntity();
        e.setId(p.getId());
        e.setUserId(p.getUserId());
        e.setCourseId(p.getCourseId());
        e.setStatus(p.getStatus());
        e.setCompletedDate(p.getCompletedDate());
        return e;
    }
}

