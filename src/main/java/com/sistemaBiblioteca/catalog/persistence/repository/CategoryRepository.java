package com.sistemaBiblioteca.catalog.persistence.repository;

import com.sistemaBiblioteca.catalog.persistence.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}