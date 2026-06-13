package org.example.Itiplab3.service;

import org.example.Itiplab3.dto.UserCreateDto;
import org.example.Itiplab3.entity.User;
import org.example.Itiplab3.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldGetUserById() {
        User user = new User();
        user.setId(1L);
        user.setName("Александр");
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        var result = userService.getUserById(1L);
        assertNotNull(result);
        assertEquals("Александр", result.getName());
    }

    @Test
    void shouldDeleteUserAndVerify() {
        when(userRepository.existsById(1L)).thenReturn(true);
        doNothing().when(userRepository).deleteById(1L);
        userService.deleteUser(1L);
        verify(userRepository, times(1)).deleteById(1L);
    }
}