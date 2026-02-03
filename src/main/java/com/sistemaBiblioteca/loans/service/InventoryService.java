package com.sistemaBiblioteca.loans.service;

import com.sistemaBiblioteca.exception.NotFoundException;
import com.sistemaBiblioteca.loans.dto.InventoryDTO;
import com.sistemaBiblioteca.loans.mapper.InventoryMapper;
import com.sistemaBiblioteca.loans.persistence.entity.Inventory;
import com.sistemaBiblioteca.loans.persistence.repository.InventoryRepository;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public InventoryDTO createInventory(Inventory inventory) {
        log.info("create inventory");
        return InventoryMapper.toDTO(inventoryRepository.save(inventory));
    }

    public InventoryDTO getInventoryById(Integer id) {
        log.info("Get inventory by ID: {}", id);
        Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Inventory not found with id " + id));
        return InventoryMapper.toDTO(inventory);
    }

    public List<InventoryDTO> getAllInventories() {
        log.info("get all inventories");
        return inventoryRepository.findAll().stream().map(InventoryMapper::toDTO).collect(Collectors.toList());
    }

    public void deleteInventory(Integer id) {
        log.info("Deleting inventory with ID: {}", id);
        Inventory inventory = inventoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Inventory not found with id " + id));
        inventoryRepository.delete(inventory);
    }
}
