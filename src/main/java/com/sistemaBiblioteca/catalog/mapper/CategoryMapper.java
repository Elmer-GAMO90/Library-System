package com.sistemaBiblioteca.catalog.mapper;

import com.sistemaBiblioteca.catalog.dto.CategoryDTO;
import com.sistemaBiblioteca.catalog.persistence.entity.Category;

public class CategoryMapper {

    public static CategoryDTO toDTO(Category category) {
        CategoryDTO dto = new CategoryDTO();
        dto.setId(category.getId());
        dto.setName(category.getName());
        return dto;
    }
}
