package com.sistemaBiblioteca.users.mapper;

import com.sistemaBiblioteca.users.dto.UserRequestDTO;
import com.sistemaBiblioteca.users.dto.UserDTO;
import com.sistemaBiblioteca.users.persistence.entity.Role;
import com.sistemaBiblioteca.users.persistence.entity.User;

import java.util.Set;
import java.util.stream.Collectors;

public class UserMapper {

    public static UserDTO toDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setRoles(user.getRoles().stream().map(Role::getName).collect(Collectors.toSet()));
        return dto;
    }

    public static User toEntity(UserRequestDTO dto, Set<Role> roles) {
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setRoles(roles);
        return user;
    }

}
