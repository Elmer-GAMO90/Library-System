package com.sistemaBiblioteca.loans.mapper;

import com.sistemaBiblioteca.loans.dto.LoanDTO;
import com.sistemaBiblioteca.loans.persistence.entity.Loan;

public class LoanMapper {

    public static LoanDTO toDTO(Loan loan) {
        LoanDTO dto = new LoanDTO();
        dto.setId(loan.getId());
        dto.setUserId(loan.getUser().getId());
        dto.setStatus(loan.getStatus().getStatus());
        dto.setLoanDate(loan.getLoanDate());
        dto.setReturnDate(loan.getReturnDate());
        return dto;
    }
}
