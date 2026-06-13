package org.example.Itiplab3.dto;

import lombok.Getter;
import org.example.Itiplab3.entity.Role;
import org.example.Itiplab3.entity.Status;

@Getter
public class UserResponseDto {
    @Getter
    private String username;
    @Getter
    private Role role;
    @Getter
    private String name;
    @Getter
    private Status status;

    public UserResponseDto(String username, Role role, Status status, String name) {
        this.username = username;
        this.role = role;
        this.status = status;
        this.name = name;
    }
}


