package com.sistemaBiblioteca.users.mapper;

import com.sistemaBiblioteca.users.dto.RoleDTO;
import com.sistemaBiblioteca.users.dto.RoleRequestDTO;
import com.sistemaBiblioteca.users.persistence.entity.Role;

public class RoleMapper {

    public static RoleDTO toDTO(Role role) {
        RoleDTO dto = new RoleDTO();
        dto.setId(role.getId());
        dto.setName(role.getName());
        return dto;
    }

    public static Role toEntity(RoleRequestDTO dto) {
        Role role = new Role();
        role.setName(dto.getName());
        return role;
    }
}
