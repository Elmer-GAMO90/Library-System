package com.sistemaBiblioteca.loans.controller;

import com.sistemaBiblioteca.loans.dto.ReturnDTO;
import com.sistemaBiblioteca.loans.persistence.entity.ReturnBook;
import com.sistemaBiblioteca.loans.service.ReturnService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/returns")
public class ReturnController {

    private final ReturnService returnService;

    public ReturnController(ReturnService returnService) {
        this.returnService = returnService;
    }

    @PostMapping("/{loanId}")
    public ResponseEntity<ReturnDTO> createReturn(@PathVariable Integer loanId, @RequestBody ReturnBook returnBook) {
        return new ResponseEntity<>(returnService.createReturn(loanId, returnBook), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReturnDTO> getReturn(@PathVariable Integer id) {
        return ResponseEntity.ok(returnService.getReturnById(id));
    }

    @GetMapping
    public ResponseEntity<List<ReturnDTO>> getAllReturns() {
        return ResponseEntity.ok(returnService.getAllReturns());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReturn(@PathVariable Integer id) {
        returnService.deleteReturn(id);
        return ResponseEntity.noContent().build();
    }
}
