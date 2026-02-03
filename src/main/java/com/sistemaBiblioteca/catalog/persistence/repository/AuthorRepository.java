package com.sistemaBiblioteca.catalog.persistence.repository;

import com.sistemaBiblioteca.catalog.persistence.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Integer> {
}