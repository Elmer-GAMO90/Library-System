package com.sistemaBiblioteca.catalog.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class BookDTO {

    private Integer id;
    private String title;
    private String category;
    private Set<String> authors;
}
