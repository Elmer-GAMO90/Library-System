package com.sistemaBiblioteca.users.service;

import com.sistemaBiblioteca.exception.NotFoundException;
import com.sistemaBiblioteca.users.dto.UserDTO;
import com.sistemaBiblioteca.users.dto.UserRequestDTO;
import com.sistemaBiblioteca.users.mapper.UserMapper;
import com.sistemaBiblioteca.users.persistence.entity.Role;
import com.sistemaBiblioteca.users.persistence.entity.User;
import com.sistemaBiblioteca.users.persistence.repository.RoleRepository;
import com.sistemaBiblioteca.users.persistence.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    public UserDTO createUser(UserRequestDTO dto) {
        log.info("create users");
        Set<Role> roles = new HashSet<>();
        if (dto.getRoles() != null) {
            for (String roleName : dto.getRoles()) {
                Role role = roleRepository.findByName(roleName)
                        .orElseThrow(() -> new NotFoundException("Role not found: " + roleName));
                roles.add(role);
            }
        }
        User user = UserMapper.toEntity(dto, roles);
        return UserMapper.toDTO(userRepository.save(user));
    }

    public UserDTO getUserById(Integer id) {
        log.info("Get user by ID: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id " + id));
        return UserMapper.toDTO(user);
    }

    public List<UserDTO> getAllUsers() {
        log.info("get all users");
        return userRepository.findAll().stream().map(UserMapper::toDTO).collect(Collectors.toList());
    }

    public UserDTO updateUser(Integer id, UserRequestDTO dto) {
        log.info("Updating user with ID: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id " + id));
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());

        Set<Role> roles = new HashSet<>();
        if (dto.getRoles() != null) {
            for (String roleName : dto.getRoles()) {
                Role role = roleRepository.findByName(roleName)
                        .orElseThrow(() -> new NotFoundException("Role not found: " + roleName));
                roles.add(role);
            }
        }
        user.setRoles(roles);

        return UserMapper.toDTO(userRepository.save(user));
    }

    public void deleteUser(Integer id) {
        log.info("Deleting user with ID: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found with id " + id));
        userRepository.delete(user);
    }
}
