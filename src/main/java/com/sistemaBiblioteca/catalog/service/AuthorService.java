package com.sistemaBiblioteca.catalog.service;

import com.sistemaBiblioteca.catalog.dto.AuthorDTO;
import com.sistemaBiblioteca.catalog.mapper.AuthorMapper;
import com.sistemaBiblioteca.catalog.persistence.entity.Author;
import com.sistemaBiblioteca.catalog.persistence.repository.AuthorRepository;
import com.sistemaBiblioteca.exception.NotFoundException;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public AuthorDTO createAuthor(String name) {
        log.info("create author");
        Author author = new Author();
        author.setName(name);
        return AuthorMapper.toDTO(authorRepository.save(author));
    }

    public AuthorDTO getAuthorById(Integer id) {
        log.info("Get author by ID: {}", id);
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Author not found with id " + id));
        return AuthorMapper.toDTO(author);
    }

    public List<AuthorDTO> getAllAuthors() {
        log.info("get all author");
        return authorRepository.findAll().stream().map(AuthorMapper::toDTO).collect(Collectors.toList());
    }

    public AuthorDTO updateAuthor(Integer id, String name) {
        log.info("Updating author with ID: {}", id);
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Author not found with id " + id));
        author.setName(name);
        return AuthorMapper.toDTO(authorRepository.save(author));
    }

    public void deleteAuthor(Integer id) {
        log.info("Deleting author with ID: {}", id);
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Author not found with id " + id));
        authorRepository.delete(author);
    }
}
