package com.sistemaBiblioteca.loans.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class LoanDTO {

    private Integer id;
    private Integer userId;
    private String status;
    private LocalDate loanDate;
    private LocalDate returnDate;
}
