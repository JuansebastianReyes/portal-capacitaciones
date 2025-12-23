package com.portalCapacitaciones.infrastructure.persistence.adapter;

import com.portalCapacitaciones.domain.model.UserProgress;
import com.portalCapacitaciones.domain.port.UserProgressRepository;
import com.portalCapacitaciones.infrastructure.persistence.mapper.UserProgressMapper;
import com.portalCapacitaciones.infrastructure.persistence.repository.UserProgressJpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Repository;

@Repository
public class UserProgressRepositoryAdapter implements UserProgressRepository {
    private final UserProgressJpaRepository jpa;

    public UserProgressRepositoryAdapter(UserProgressJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<UserProgress> findByUserId(Long userId) {
        return jpa.findByUserId(userId).stream().map(UserProgressMapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public Optional<UserProgress> findByUserIdAndCourseId(Long userId, Long courseId) {
        return jpa.findByUserIdAndCourseId(userId, courseId).map(UserProgressMapper::toDomain);
    }

    @Override
    public UserProgress save(UserProgress progress) {
        return UserProgressMapper.toDomain(jpa.save(UserProgressMapper.toEntity(progress)));
    }

    @Override
    public UserProgress update(UserProgress progress) {
        return UserProgressMapper.toDomain(jpa.save(UserProgressMapper.toEntity(progress)));
    }
}

