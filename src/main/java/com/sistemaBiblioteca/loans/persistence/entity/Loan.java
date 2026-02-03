package com.sistemaBiblioteca.loans.persistence.entity;

import com.sistemaBiblioteca.users.persistence.entity.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "loans")
@Getter
@Setter
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "status_id")
    private LoanStatus status;

    @Column(nullable = false)
    private LocalDate loanDate;

    @Column
    private LocalDate returnDate;
}
