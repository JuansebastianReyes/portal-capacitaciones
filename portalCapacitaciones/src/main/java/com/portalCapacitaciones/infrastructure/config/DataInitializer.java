package com.portalCapacitaciones.infrastructure.config;

import com.portalCapacitaciones.domain.model.Course;
import com.portalCapacitaciones.domain.model.User;
import com.portalCapacitaciones.domain.model.UserProgress;
import com.portalCapacitaciones.domain.port.CourseRepository;
import com.portalCapacitaciones.domain.port.UserProgressRepository;
import com.portalCapacitaciones.domain.port.UserRepository;
import jakarta.annotation.PostConstruct;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final UserProgressRepository progressRepository;

    public DataInitializer(
            UserRepository userRepository,
            CourseRepository courseRepository,
            UserProgressRepository progressRepository
    ) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
        this.progressRepository = progressRepository;
    }

    @PostConstruct
    public void init() {
        User admin = userRepository.findByUsername("admin")
                .orElseGet(() -> userRepository.save(User.builder().username("admin").password("admin123").role("ADMIN").build()));

        User user = userRepository.findByUsername("user")
                .orElseGet(() -> userRepository.save(User.builder().username("user").password("user123").role("USER").build()));

        User alice = userRepository.findByUsername("alice")
                .orElseGet(() -> userRepository.save(User.builder().username("alice").password("alice123").role("USER").build()));

        User bob = userRepository.findByUsername("bob")
                .orElseGet(() -> userRepository.save(User.builder().username("bob").password("bob123").role("USER").build()));

        if (courseRepository.findAll().isEmpty()) {
            Course c1 = courseRepository.save(Course.builder().title("Fullstack 101").description("Fundamentos web").module("Fullstack").badgeUrl(null).build());
            Course c2 = courseRepository.save(Course.builder().title("APIs con Spring").description("Construye APIs REST").module("APIs e Integraciones").badgeUrl(null).build());
            Course c3 = courseRepository.save(Course.builder().title("Cloud Deploy").description("Despliegue en Cloud").module("Cloud").badgeUrl(null).build());
            Course c4 = courseRepository.save(Course.builder().title("Data Pipelines").description("ETL y orquestación").module("Data Engineer").badgeUrl(null).build());
            Course c5 = courseRepository.save(Course.builder().title("Angular Avanzado").description("Componentes y señales").module("Fullstack").badgeUrl(null).build());
            Course c6 = courseRepository.save(Course.builder().title("Kafka Basics").description("Mensajería y streaming").module("APIs e Integraciones").badgeUrl(null).build());

            seedProgressForUser(alice, List.of(c1, c2));
            seedProgressForUser(bob, List.of(c3, c4));
        }
    }

    private void seedProgressForUser(User u, List<Course> courses) {
        if (courses.isEmpty()) return;
        Course completedCourse = courses.get(0);
        Course notStartedCourse = courses.size() > 1 ? courses.get(1) : courses.get(0);

        progressRepository.save(UserProgress.builder()
                .userId(u.getId())
                .courseId(completedCourse.getId())
                .status("COMPLETED")
                .completedDate(LocalDate.now())
                .build());

        progressRepository.save(UserProgress.builder()
                .userId(u.getId())
                .courseId(notStartedCourse.getId())
                .status("NOT_STARTED")
                .completedDate(null)
                .build());
    }
}
