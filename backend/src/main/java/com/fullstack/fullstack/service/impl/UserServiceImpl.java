package com.fullstack.fullstack.service.impl;

import com.fullstack.fullstack.dto.UserDto;
import com.fullstack.fullstack.exception.ResourceNotFoundException;
import com.fullstack.fullstack.mapper.UserMapper;
import com.fullstack.fullstack.model.entity.User;
import com.fullstack.fullstack.repository.UserRepository;
import com.fullstack.fullstack.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDto> findAll() {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public UserDto findById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id " + id));
        return UserMapper.toDto(user);
    }

    @Override
    public UserDto create(UserDto userDto) {
        validateUser(userDto, null);
        User user = UserMapper.toEntity(userDto);
        user.setId(null);
        User saved = userRepository.save(user);
        return UserMapper.toDto(saved);
    }

    @Override
    public UserDto update(Long id, UserDto userDto) {
        validateUser(userDto, id);
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id " + id));
        UserMapper.updateEntity(existing, userDto);
        User saved = userRepository.save(existing);
        return UserMapper.toDto(saved);
    }

    @Override
    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuario no encontrado con id " + id);
        }
        userRepository.deleteById(id);
    }

    private void validateUser(UserDto userDto, Long id) {
        if (userDto.getFirstName() == null || userDto.getFirstName().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        if (userDto.getLastName() == null || userDto.getLastName().isBlank()) {
            throw new IllegalArgumentException("El apellido es obligatorio.");
        }
        if (userDto.getEmail() == null || userDto.getEmail().isBlank()) {
            throw new IllegalArgumentException("El correo es obligatorio.");
        }
        if (userDto.getRole() == null || userDto.getRole().isBlank()) {
            throw new IllegalArgumentException("El rol es obligatorio.");
        }
        if (userDto.getStatus() == null || userDto.getStatus().isBlank()) {
            throw new IllegalArgumentException("El estado es obligatorio.");
        }

        boolean emailExists = (id == null)
                ? userRepository.existsByEmail(userDto.getEmail())
                : userRepository.existsByEmailAndIdNot(userDto.getEmail(), id);

        if (emailExists) {
            throw new IllegalArgumentException("Ya existe un usuario con ese correo.");
        }
    }
}
