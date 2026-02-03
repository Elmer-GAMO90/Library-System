package com.sistemaBiblioteca.loans.mapper;

import com.sistemaBiblioteca.loans.dto.InventoryDTO;
import com.sistemaBiblioteca.loans.persistence.entity.Inventory;

public class InventoryMapper {

    public static InventoryDTO toDTO(Inventory inventory) {
        InventoryDTO dto = new InventoryDTO();
        dto.setId(inventory.getId());
        dto.setBookId(inventory.getBook().getId());
        dto.setQuantity(inventory.getQuantity());
        return dto;
    }
}
