package com.sistemaBiblioteca.catalog.mapper;

import com.sistemaBiblioteca.catalog.dto.AuthorDTO;
import com.sistemaBiblioteca.catalog.persistence.entity.Author;

public class AuthorMapper {

    public static AuthorDTO toDTO(Author author) {
        AuthorDTO dto = new AuthorDTO();
        dto.setId(author.getId());
        dto.setName(author.getName());
        return dto;
    }
}
