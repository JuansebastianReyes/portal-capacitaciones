package com.portalCapacitaciones.application;

import com.portalCapacitaciones.domain.model.Course;
import com.portalCapacitaciones.domain.port.CourseRepository;
import com.portalCapacitaciones.shared.NotFoundException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> listAll() {
        return courseRepository.findAll();
    }

    public List<Course> listByModule(String module) {
        return courseRepository.findByModule(module);
    }

    public Course getById(Long id) {
        return courseRepository.findById(id).orElseThrow(() -> new NotFoundException("Curso no encontrado"));
    }

    public Course create(Course course) {
        course.setId(null);
        return courseRepository.save(course);
    }

    public Course update(Long id, Course course) {
        courseRepository.findById(id).orElseThrow(() -> new NotFoundException("Curso no encontrado"));
        course.setId(id);
        return courseRepository.update(id, course);
    }
}

