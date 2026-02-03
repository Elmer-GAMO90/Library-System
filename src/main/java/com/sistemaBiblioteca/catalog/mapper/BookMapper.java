package com.sistemaBiblioteca.catalog.mapper;

import com.sistemaBiblioteca.catalog.dto.BookDTO;
import com.sistemaBiblioteca.catalog.persistence.entity.Book;
import com.sistemaBiblioteca.catalog.persistence.entity.Author;

import java.util.stream.Collectors;

public class BookMapper {

    public static BookDTO toDTO(Book book) {
        BookDTO dto = new BookDTO();
        dto.setId(book.getId());
        dto.setTitle(book.getTitle());
        dto.setCategory(book.getCategory() != null ? book.getCategory().getName() : null);
        dto.setAuthors(book.getAuthors().stream().map(Author::getName).collect(Collectors.toSet()));
        return dto;
    }
}
