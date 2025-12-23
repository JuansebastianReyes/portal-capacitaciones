package com.portalCapacitaciones.infrastructure.rest;

import com.portalCapacitaciones.application.AuthService;
import com.portalCapacitaciones.application.ProgressService;
import com.portalCapacitaciones.application.CourseService;
import com.portalCapacitaciones.domain.model.User;
import com.portalCapacitaciones.domain.model.UserProgress;
import com.portalCapacitaciones.domain.model.Course;
import com.portalCapacitaciones.infrastructure.rest.dto.ProgressItemResponse;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/progress")
public class ProgressController {
    private final ProgressService progressService;
    private final AuthService authService;
    private final CourseService courseService;

    public ProgressController(ProgressService progressService, AuthService authService, CourseService courseService) {
        this.progressService = progressService;
        this.authService = authService;
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<List<ProgressItemResponse>> list(@RequestHeader(name = "Authorization", required = false) String authorization) {
        User user = authFromHeader(authorization);
        List<ProgressItemResponse> items = progressService.listForUser(user.getId()).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(items);
    }

    @PostMapping("/{courseId}/start")
    public ResponseEntity<ProgressItemResponse> start(@PathVariable Long courseId, @RequestHeader(name = "Authorization", required = false) String authorization) {
        User user = authFromHeader(authorization);
        UserProgress p = progressService.start(user.getId(), courseId);
        return new ResponseEntity<>(toResponse(p), HttpStatus.CREATED);
    }

    @PostMapping("/{courseId}/complete")
    public ResponseEntity<ProgressItemResponse> complete(@PathVariable Long courseId, @RequestHeader(name = "Authorization", required = false) String authorization) {
        User user = authFromHeader(authorization);
        UserProgress p = progressService.complete(user.getId(), courseId);
        return ResponseEntity.ok(toResponse(p));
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

    private ProgressItemResponse toResponse(UserProgress p) {
        Course c = courseService.getById(p.getCourseId());
        return new ProgressItemResponse(
                p.getId(),
                p.getUserId(),
                p.getCourseId(),
                p.getStatus(),
                p.getCompletedDate(),
                c.getTitle(),
                c.getModule(),
                c.getDescription(),
                c.getBadgeUrl()
        );
    }
}
