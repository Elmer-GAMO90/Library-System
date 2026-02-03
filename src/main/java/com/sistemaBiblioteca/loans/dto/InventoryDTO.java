package com.sistemaBiblioteca.loans.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InventoryDTO {

    private Integer id;
    private Integer bookId;
    private int quantity;
}
