package com.sistemaBiblioteca.loans.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class LoanRequestDTO {

    private Integer userId;
    private Integer statusId;
    private LocalDate loanDate;
    private LocalDate returnDate;
}
