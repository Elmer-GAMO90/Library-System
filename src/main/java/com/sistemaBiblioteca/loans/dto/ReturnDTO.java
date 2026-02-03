package com.sistemaBiblioteca.loans.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ReturnDTO {

    private Integer id;
    private Integer loanId;
    private LocalDate returnDate;
}
