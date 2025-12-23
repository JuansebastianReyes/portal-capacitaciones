package com.portalCapacitaciones.domain.port;

import com.portalCapacitaciones.domain.model.Course;
import java.util.List;
import java.util.Optional;

public interface CourseRepository {
    List<Course> findAll();
    List<Course> findByModule(String module);
    Optional<Course> findById(Long id);
    Course save(Course course);
    Course update(Long id, Course course);
}

