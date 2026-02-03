package com.sistemaBiblioteca.loans.persistence.repository;

import com.sistemaBiblioteca.loans.persistence.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, Integer> {
}
