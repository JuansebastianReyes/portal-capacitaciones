package com.portalCapacitaciones.infrastructure.persistence.mapper;

import com.portalCapacitaciones.domain.model.Course;
import com.portalCapacitaciones.infrastructure.persistence.entity.CourseEntity;

public class CourseMapper {
    public static Course toDomain(CourseEntity e) {
        return Course.builder()
                .id(e.getId())
                .title(e.getTitle())
                .description(e.getDescription())
                .module(e.getModule())
                .badgeUrl(e.getBadgeUrl())
                .build();
    }

    public static CourseEntity toEntity(Course c) {
        CourseEntity e = new CourseEntity();
        e.setId(c.getId());
        e.setTitle(c.getTitle());
        e.setDescription(c.getDescription());
        e.setModule(c.getModule());
        e.setBadgeUrl(c.getBadgeUrl());
        return e;
    }
}

