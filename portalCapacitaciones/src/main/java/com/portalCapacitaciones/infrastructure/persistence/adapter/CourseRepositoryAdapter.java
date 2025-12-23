package com.portalCapacitaciones.infrastructure.persistence.adapter;

import com.portalCapacitaciones.domain.model.Course;
import com.portalCapacitaciones.domain.port.CourseRepository;
import com.portalCapacitaciones.infrastructure.persistence.entity.CourseEntity;
import com.portalCapacitaciones.infrastructure.persistence.mapper.CourseMapper;
import com.portalCapacitaciones.infrastructure.persistence.repository.CourseJpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Repository;

@Repository
public class CourseRepositoryAdapter implements CourseRepository {
    private final CourseJpaRepository jpa;

    public CourseRepositoryAdapter(CourseJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<Course> findAll() {
        return jpa.findAll().stream().map(CourseMapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public List<Course> findByModule(String module) {
        return jpa.findByModule(module).stream().map(CourseMapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public Optional<Course> findById(Long id) {
        return jpa.findById(id).map(CourseMapper::toDomain);
    }

    @Override
    public Course save(Course course) {
        CourseEntity saved = jpa.save(CourseMapper.toEntity(course));
        return CourseMapper.toDomain(saved);
    }

    @Override
    public Course update(Long id, Course course) {
        CourseEntity entity = jpa.findById(id).orElseThrow();
        entity.setTitle(course.getTitle());
        entity.setDescription(course.getDescription());
        entity.setModule(course.getModule());
        entity.setBadgeUrl(course.getBadgeUrl());
        return CourseMapper.toDomain(jpa.save(entity));
    }
}

