package com.sistemaBiblioteca.catalog.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class BookRequestDTO {

    private String title;
    private Integer categoryId;
    private Set<Integer> authorIds;
}
