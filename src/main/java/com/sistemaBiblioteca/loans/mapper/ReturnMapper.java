package com.sistemaBiblioteca.loans.mapper;

import com.sistemaBiblioteca.loans.dto.ReturnDTO;
import com.sistemaBiblioteca.loans.persistence.entity.ReturnBook;

public class ReturnMapper {

    public static ReturnDTO toDTO(ReturnBook returnBook) {
        ReturnDTO dto = new ReturnDTO();
        dto.setId(returnBook.getId());
        dto.setLoanId(returnBook.getLoan().getId());
        dto.setReturnDate(returnBook.getReturnDate());
        return dto;
    }
}
