package com.portalCapacitaciones.infrastructure.persistence.repository;

import com.portalCapacitaciones.infrastructure.persistence.entity.CourseEntity;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseJpaRepository extends JpaRepository<CourseEntity, Long> {
    List<CourseEntity> findByModule(String module);
}

