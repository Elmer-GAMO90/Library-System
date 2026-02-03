package com.sistemaBiblioteca.loans.service;

import com.sistemaBiblioteca.exception.NotFoundException;
import com.sistemaBiblioteca.loans.dto.LoanDTO;
import com.sistemaBiblioteca.loans.dto.LoanRequestDTO;
import com.sistemaBiblioteca.loans.mapper.LoanMapper;
import com.sistemaBiblioteca.loans.persistence.entity.Loan;
import com.sistemaBiblioteca.loans.persistence.entity.LoanStatus;
import com.sistemaBiblioteca.loans.persistence.repository.LoanRepository;
import com.sistemaBiblioteca.loans.persistence.repository.LoanStatusRepository;
import com.sistemaBiblioteca.users.persistence.entity.User;
import com.sistemaBiblioteca.users.persistence.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
public class LoanService {

    private final LoanRepository loanRepository;
    private final UserRepository userRepository;
    private final LoanStatusRepository loanStatusRepository;

    public LoanService(LoanRepository loanRepository, UserRepository userRepository, LoanStatusRepository loanStatusRepository) {
        this.loanRepository = loanRepository;
        this.userRepository = userRepository;
        this.loanStatusRepository = loanStatusRepository;
    }

    public LoanDTO createLoan(LoanRequestDTO dto) {
        log.info("create loan");
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new NotFoundException("User not found with id " + dto.getUserId()));
        LoanStatus status = loanStatusRepository.findById(dto.getStatusId())
                .orElseThrow(() -> new NotFoundException("Status not found with id " + dto.getStatusId()));

        Loan loan = new Loan();
        loan.setUser(user);
        loan.setStatus(status);
        loan.setLoanDate(dto.getLoanDate());
        loan.setReturnDate(dto.getReturnDate());

        return LoanMapper.toDTO(loanRepository.save(loan));
    }

    public LoanDTO getLoanById(Integer id) {
        log.info("Get loan by ID: {}", id);
        return LoanMapper.toDTO(loanRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Loan not found with id " + id)));
    }

    public List<LoanDTO> getAllLoans() {
        log.info("get all loans");
        return loanRepository.findAll().stream().map(LoanMapper::toDTO).collect(Collectors.toList());
    }

    public void deleteLoan(Integer id) {
        log.info("Deleting loan with ID: {}", id);
        Loan loan = loanRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Loan not found with id " + id));
        loanRepository.delete(loan);
    }
}
