package com.sistemaBiblioteca.users.persistence.repository;

import com.sistemaBiblioteca.users.persistence.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    Optional<Role> findByName(String name);
}
