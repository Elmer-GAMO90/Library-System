package com.sistemaBiblioteca.loans.service;

import com.sistemaBiblioteca.exception.NotFoundException;
import com.sistemaBiblioteca.loans.dto.ReturnDTO;
import com.sistemaBiblioteca.loans.mapper.ReturnMapper;
import com.sistemaBiblioteca.loans.persistence.entity.Loan;
import com.sistemaBiblioteca.loans.persistence.entity.ReturnBook;
import com.sistemaBiblioteca.loans.persistence.repository.LoanRepository;
import com.sistemaBiblioteca.loans.persistence.repository.ReturnRepository;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
public class ReturnService {

    private final ReturnRepository returnRepository;
    private final LoanRepository loanRepository;

    public ReturnService(ReturnRepository returnRepository, LoanRepository loanRepository) {
        this.returnRepository = returnRepository;
        this.loanRepository = loanRepository;
    }

    public ReturnDTO createReturn(Integer loanId, ReturnBook returnBook) {
        log.info("create returns");
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new NotFoundException("Loan not found with id " + loanId));
        returnBook.setLoan(loan);
        return ReturnMapper.toDTO(returnRepository.save(returnBook));
    }

    public ReturnDTO getReturnById(Integer id) {
        log.info("Get returns by ID: {}", id);
        ReturnBook returnBook = returnRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Return not found with id " + id));
        return ReturnMapper.toDTO(returnBook);
    }

    public List<ReturnDTO> getAllReturns() {
        log.info("get all returns");
        return returnRepository.findAll().stream().map(ReturnMapper::toDTO).collect(Collectors.toList());
    }

    public void deleteReturn(Integer id) {
        log.info("Deleting return with ID: {}", id);
        ReturnBook returnBook = returnRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Return not found with id " + id));
        returnRepository.delete(returnBook);
    }
}
