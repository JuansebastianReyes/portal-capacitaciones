package com.portalCapacitaciones.infrastructure.rest;

import com.portalCapacitaciones.application.AuthService;
import com.portalCapacitaciones.application.CourseService;
import com.portalCapacitaciones.domain.model.Course;
import com.portalCapacitaciones.domain.model.User;
import com.portalCapacitaciones.infrastructure.rest.dto.CourseRequest;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService courseService;
    private final AuthService authService;

    public CourseController(CourseService courseService, AuthService authService) {
        this.courseService = courseService;
        this.authService = authService;
    }

    @GetMapping
    public ResponseEntity<List<Course>> list(@RequestParam(value = "module", required = false) String module) {
        if (module != null && !module.isBlank()) {
            return ResponseEntity.ok(courseService.listByModule(module));
        }
        return ResponseEntity.ok(courseService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> detail(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Course> create(@Valid @RequestBody CourseRequest req, @RequestHeader(name = "Authorization", required = false) String authorization) {
        User user = authFromHeader(authorization);
        authService.requireAdmin(user);
        Course created = courseService.create(Course.builder()
                .title(req.getTitle())
                .description(req.getDescription())
                .module(req.getModule())
                .badgeUrl(req.getBadgeUrl())
                .build());
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> update(@PathVariable Long id, @Valid @RequestBody CourseRequest req, @RequestHeader(name = "Authorization", required = false) String authorization) {
        User user = authFromHeader(authorization);
        authService.requireAdmin(user);
        Course updated = courseService.update(id, Course.builder()
                .id(id)
                .title(req.getTitle())
                .description(req.getDescription())
                .module(req.getModule())
                .badgeUrl(req.getBadgeUrl())
                .build());
        return ResponseEntity.ok(updated);
    }

    private User authFromHeader(String authorization) {
        String token = parseToken(authorization);
        return authService.currentUser(token);
    }

    private String parseToken(String authorization) {
        if (authorization == null) return null;
        if (authorization.startsWith("Bearer ")) return authorization.substring(7);
        return authorization;
    }
}

