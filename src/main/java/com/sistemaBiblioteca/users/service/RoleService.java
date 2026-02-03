package com.sistemaBiblioteca.users.service;

import com.sistemaBiblioteca.exception.NotFoundException;
import com.sistemaBiblioteca.users.dto.RoleDTO;
import com.sistemaBiblioteca.users.dto.RoleRequestDTO;
import com.sistemaBiblioteca.users.mapper.RoleMapper;
import com.sistemaBiblioteca.users.persistence.entity.Role;
import com.sistemaBiblioteca.users.persistence.repository.RoleRepository;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public RoleDTO createRole(RoleRequestDTO dto) {
        log.info("create roles");
        Role role = RoleMapper.toEntity(dto);
        return RoleMapper.toDTO(roleRepository.save(role));
    }

    public RoleDTO getRoleById(Integer id) {
        log.info("Get role by ID: {}", id);
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Role not found with id " + id));
        return RoleMapper.toDTO(role);
    }

    public List<RoleDTO> getAllRoles() {
        log.info("get all roles");
        return roleRepository.findAll().stream().map(RoleMapper::toDTO).collect(Collectors.toList());
    }

    public RoleDTO updateRole(Integer id, RoleRequestDTO dto) {
        log.info("Updating role with ID: {}", id);
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Role not found with id " + id));
        role.setName(dto.getName());
        return RoleMapper.toDTO(roleRepository.save(role));
    }

    public void deleteRole(Integer id) {
        log.info("Deleting role with ID: {}", id);
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Role not found with id " + id));
        roleRepository.delete(role);
    }
}
