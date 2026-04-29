package com.fullstack.fullstack.mapper;

import com.fullstack.fullstack.dto.UserDto;
import com.fullstack.fullstack.model.entity.User;

public final class UserMapper {

    private UserMapper() {
    }

    public static UserDto toDto(User entity) {
        if (entity == null) {
            return null;
        }
        return UserDto.builder()
                .id(entity.getId())
                .firstName(entity.getFirstName())
                .lastName(entity.getLastName())
                .email(entity.getEmail())
                .phone(entity.getPhone())
                .role(entity.getRole())
                .status(entity.getStatus())
                .position(entity.getPosition())
                .photoUrl(entity.getPhotoUrl())
                .build();
    }

    public static User toEntity(UserDto dto) {
        if (dto == null) {
            return null;
        }
        return User.builder()
                .id(dto.getId())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .role(dto.getRole())
                .status(dto.getStatus())
                .position(dto.getPosition())
                .photoUrl(dto.getPhotoUrl())
                .build();
    }

    public static void updateEntity(User entity, UserDto dto) {
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setEmail(dto.getEmail());
        entity.setPhone(dto.getPhone());
        entity.setRole(dto.getRole());
        entity.setStatus(dto.getStatus());
        entity.setPosition(dto.getPosition());
        entity.setPhotoUrl(dto.getPhotoUrl());
    }
}
