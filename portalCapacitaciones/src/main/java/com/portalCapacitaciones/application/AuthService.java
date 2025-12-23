package com.portalCapacitaciones.application;

import com.portalCapacitaciones.domain.model.User;
import com.portalCapacitaciones.domain.port.UserRepository;
import com.portalCapacitaciones.shared.BadRequestException;
import com.portalCapacitaciones.shared.ForbiddenException;
import com.portalCapacitaciones.shared.UnauthorizedException;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final Map<String, Long> tokens = new ConcurrentHashMap<>();

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String login(String username, String password) {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UnauthorizedException("Credenciales inválidas"));
        if (!user.getPassword().equals(password)) {
            throw new UnauthorizedException("Credenciales inválidas");
        }
        String token = UUID.randomUUID().toString();
        tokens.put(token, user.getId());
        return token;
    }

    public User currentUser(String token) {
        if (token == null || token.isBlank()) {
            throw new UnauthorizedException("Token requerido");
        }
        Long userId = tokens.get(token);
        if (userId == null) {
            throw new UnauthorizedException("Token inválido");
        }
        return userRepository.findById(userId).orElseThrow(() -> new BadRequestException("Usuario no encontrado"));
    }

    public void requireAdmin(User user) {
        if (user == null || user.getRole() == null || !user.getRole().equalsIgnoreCase("ADMIN")) {
            throw new ForbiddenException("Permisos insuficientes");
        }
    }
}
