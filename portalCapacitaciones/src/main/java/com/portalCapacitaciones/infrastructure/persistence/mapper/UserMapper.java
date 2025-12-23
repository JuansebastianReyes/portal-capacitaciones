package com.portalCapacitaciones.infrastructure.persistence.mapper;

import com.portalCapacitaciones.domain.model.User;
import com.portalCapacitaciones.infrastructure.persistence.entity.UserEntity;

public class UserMapper {
    public static User toDomain(UserEntity e) {
        return User.builder()
                .id(e.getId())
                .username(e.getUsername())
                .password(e.getPassword())
                .role(e.getRole())
                .build();
    }

    public static UserEntity toEntity(User u) {
        UserEntity e = new UserEntity();
        e.setId(u.getId());
        e.setUsername(u.getUsername());
        e.setPassword(u.getPassword());
        e.setRole(u.getRole());
        return e;
    }
}

