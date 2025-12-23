package com.portalCapacitaciones.infrastructure.persistence.repository;

import com.portalCapacitaciones.infrastructure.persistence.entity.UserProgressEntity;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserProgressJpaRepository extends JpaRepository<UserProgressEntity, Long> {
    List<UserProgressEntity> findByUserId(Long userId);
    Optional<UserProgressEntity> findByUserIdAndCourseId(Long userId, Long courseId);
}
