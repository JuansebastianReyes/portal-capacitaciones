package com.portalCapacitaciones.application;

import com.portalCapacitaciones.domain.model.UserProgress;
import com.portalCapacitaciones.domain.port.UserProgressRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProgressService {
    private final UserProgressRepository progressRepository;

    public ProgressService(UserProgressRepository progressRepository) {
        this.progressRepository = progressRepository;
    }

    public List<UserProgress> listForUser(Long userId) {
        return progressRepository.findByUserId(userId);
    }

    public UserProgress start(Long userId, Long courseId) {
        UserProgress existing = progressRepository.findByUserIdAndCourseId(userId, courseId).orElse(null);
        if (existing != null) {
            existing.setStatus("STARTED");
            existing.setCompletedDate(null);
            return progressRepository.update(existing);
        }
        UserProgress p = UserProgress.builder()
                .userId(userId)
                .courseId(courseId)
                .status("STARTED")
                .build();
        return progressRepository.save(p);
    }

    public UserProgress complete(Long userId, Long courseId) {
        UserProgress p = progressRepository.findByUserIdAndCourseId(userId, courseId).orElse(null);
        if (p == null) {
            p = UserProgress.builder()
                    .userId(userId)
                    .courseId(courseId)
                    .status("COMPLETED")
                    .completedDate(LocalDate.now())
                    .build();
            return progressRepository.save(p);
        }
        p.setStatus("COMPLETED");
        p.setCompletedDate(LocalDate.now());
        return progressRepository.update(p);
    }
}

