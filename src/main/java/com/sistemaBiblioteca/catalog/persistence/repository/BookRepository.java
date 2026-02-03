package com.sistemaBiblioteca.catalog.persistence.repository;

import com.sistemaBiblioteca.catalog.persistence.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Integer> {
}
