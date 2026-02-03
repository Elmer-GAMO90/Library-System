package com.sistemaBiblioteca.catalog.service;

import com.sistemaBiblioteca.catalog.dto.CategoryDTO;
import com.sistemaBiblioteca.catalog.mapper.CategoryMapper;
import com.sistemaBiblioteca.catalog.persistence.entity.Category;
import com.sistemaBiblioteca.catalog.persistence.repository.CategoryRepository;
import com.sistemaBiblioteca.exception.NotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public CategoryDTO createCategory(String name) {
        log.info("create category");
        Category category = new Category();
        category.setName(name);
        return CategoryMapper.toDTO(categoryRepository.save(category));
    }

    public CategoryDTO getCategoryById(Integer id) {
        log.info("Get category by ID: {}", id);
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found with id " + id));
        return CategoryMapper.toDTO(category);
    }

    public List<CategoryDTO> getAllCategories() {
        log.info("get all category");
        return categoryRepository.findAll().stream().map(CategoryMapper::toDTO).collect(Collectors.toList());
    }

    public CategoryDTO updateCategory(Integer id, String name) {
        log.info("Updating category with ID: {}", id);
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found with id " + id));
        category.setName(name);
        return CategoryMapper.toDTO(categoryRepository.save(category));
    }

    public void deleteCategory(Integer id) {
        log.info("Deleting category with ID: {}", id);
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found with id " + id));
        categoryRepository.delete(category);
    }
}
