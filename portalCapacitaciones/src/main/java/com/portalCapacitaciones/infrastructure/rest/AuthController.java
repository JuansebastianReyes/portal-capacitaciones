package com.portalCapacitaciones.infrastructure.rest;

import com.portalCapacitaciones.application.AuthService;
import com.portalCapacitaciones.domain.model.User;
import com.portalCapacitaciones.infrastructure.rest.dto.AuthResponse;
import com.portalCapacitaciones.infrastructure.rest.dto.LoginRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
        String token = authService.login(req.getUsername(), req.getPassword());
        User user = authService.currentUser(token);
        return ResponseEntity.ok(new AuthResponse(token, user.getId(), user.getUsername(), user.getRole()));
    }

    @GetMapping("/current-user")
    public ResponseEntity<AuthResponse> currentUser(@RequestHeader(name = "Authorization", required = false) String authorization) {
        String token = parseToken(authorization);
        User user = authService.currentUser(token);
        return ResponseEntity.ok(new AuthResponse(token, user.getId(), user.getUsername(), user.getRole()));
    }

    private String parseToken(String authorization) {
        if (authorization == null) return null;
        if (authorization.startsWith("Bearer ")) return authorization.substring(7);
        return authorization;
    }
}

