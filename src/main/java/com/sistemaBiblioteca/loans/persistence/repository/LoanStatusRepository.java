package com.sistemaBiblioteca.loans.persistence.repository;

import com.sistemaBiblioteca.loans.persistence.entity.LoanStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanStatusRepository extends JpaRepository<LoanStatus, Integer> {
}
