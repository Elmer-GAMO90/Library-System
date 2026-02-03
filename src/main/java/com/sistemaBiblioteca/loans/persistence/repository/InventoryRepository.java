package com.sistemaBiblioteca.loans.persistence.repository;

import com.sistemaBiblioteca.loans.persistence.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory, Integer> {
}
