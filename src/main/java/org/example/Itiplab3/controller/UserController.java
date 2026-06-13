package org.example.Itiplab3.controller;

import jakarta.validation.Valid;
import org.example.Itiplab3.dto.UserCreateDto;
import org.example.Itiplab3.dto.UserResponseDto;
import org.example.Itiplab3.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/all")
    public List<UserResponseDto> getUsers() {
        return userService.getUsers();
    }

    @PostMapping("/add")
    @ResponseStatus(HttpStatus.CREATED)
    public void createUser(@Valid @RequestBody UserCreateDto userCreateDto) {
        userService.createUser(userCreateDto);
    }

    @GetMapping("/{id}")
    public UserResponseDto getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PutMapping("/{id}")
    public void updateUser(@PathVariable Long id, @Valid @RequestBody UserCreateDto userCreateDto) {
        userService.updateUser(id, userCreateDto);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    @PostMapping("/test-transaction")
    public void testTransaction(@RequestBody UserCreateDto dto) {
        userService.createUserWithBug(dto);
    }
}

