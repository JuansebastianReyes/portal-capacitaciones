package com.portalCapacitaciones.domain.port;

import com.portalCapacitaciones.domain.model.UserProgress;
import java.util.List;
import java.util.Optional;

public interface UserProgressRepository {
    List<UserProgress> findByUserId(Long userId);
    Optional<UserProgress> findByUserIdAndCourseId(Long userId, Long courseId);
    UserProgress save(UserProgress progress);
    UserProgress update(UserProgress progress);
}

