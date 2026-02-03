package com.sistemaBiblioteca.loans.persistence.repository;

import com.sistemaBiblioteca.loans.persistence.entity.ReturnBook;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReturnRepository extends JpaRepository<ReturnBook, Integer> {
}
