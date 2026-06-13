package org.example.Itiplab3.service;

import jakarta.transaction.Transactional;
import org.example.Itiplab3.dto.UserCreateDto;
import org.example.Itiplab3.dto.UserResponseDto;
import org.example.Itiplab3.entity.Role;
import org.example.Itiplab3.entity.Status;
import org.example.Itiplab3.entity.User;
import org.example.Itiplab3.repository.UserRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UserResponseDto> getUsers() {
        return userRepository.findAll().stream()
                .map(u -> new UserResponseDto(u.getUsername(), u.getRole(), u.getStatus(), u.getName()))
                .collect(Collectors.toList());
    }

    @Transactional
    public void createUser(UserCreateDto dto) {
        saveUserToDb(dto);
    }

    @Transactional
    public void createUserWithBug(UserCreateDto dto) {
        saveUserToDb(dto);
        throw new RuntimeException("Искусственная ошибка для проверки транзакции!");
    }

    private void saveUserToDb(UserCreateDto dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());

        user.setRole(Role.valueOf(dto.getRole().toUpperCase()));
        user.setStatus(Status.ACTIVE);
        userRepository.save(user);
    }

    public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with id: " + id));
        return new UserResponseDto(user.getUsername(), user.getRole(), user.getStatus(), user.getName());
    }

    @Transactional
    public void updateUser(Long id, UserCreateDto dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with id: " + id));

        user.setUsername(dto.getUsername());
        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());

        user.setRole(Role.valueOf(dto.getRole().toUpperCase()));
        userRepository.save(user);
    }

    @Transactional
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new UsernameNotFoundException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }
}
