package com.sistemaBiblioteca.catalog.service;

import com.sistemaBiblioteca.catalog.dto.BookDTO;
import com.sistemaBiblioteca.catalog.dto.BookRequestDTO;
import com.sistemaBiblioteca.catalog.mapper.BookMapper;
import com.sistemaBiblioteca.catalog.persistence.entity.Book;
import com.sistemaBiblioteca.catalog.persistence.entity.Author;
import com.sistemaBiblioteca.catalog.persistence.entity.Category;
import com.sistemaBiblioteca.catalog.persistence.repository.BookRepository;
import com.sistemaBiblioteca.catalog.persistence.repository.AuthorRepository;
import com.sistemaBiblioteca.catalog.persistence.repository.CategoryRepository;

import com.sistemaBiblioteca.exception.NotFoundException;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
@Slf4j
public class BookService {

    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, CategoryRepository categoryRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.categoryRepository = categoryRepository;
        this.authorRepository = authorRepository;
    }

    public BookDTO createBook(BookRequestDTO dto) {
        log.info("create book");
        Book book = new Book();
        book.setTitle(dto.getTitle());

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new NotFoundException("Category not found with id " + dto.getCategoryId()));
        book.setCategory(category);

        Set<Author> authors = new HashSet<>();
        if (dto.getAuthorIds() != null) {
            for (Integer authorId : dto.getAuthorIds()) {
                Author author = authorRepository.findById(authorId)
                        .orElseThrow(() -> new NotFoundException("Author not found with id " + authorId));
                authors.add(author);
            }
        }
        book.setAuthors(authors);

        return BookMapper.toDTO(bookRepository.save(book));
    }

    public BookDTO getBookById(Integer id) {
        log.info("Get book by ID: {}", id);
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book not found with id " + id));
        return BookMapper.toDTO(book);
    }

    public List<BookDTO> getAllBooks() {
        log.info("get all book");
        return bookRepository.findAll().stream().map(BookMapper::toDTO).collect(Collectors.toList());
    }

    public BookDTO updateBook(Integer id, BookRequestDTO dto) {
        log.info("Updating book with ID: {}", id);
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book not found with id " + id));

        book.setTitle(dto.getTitle());
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new NotFoundException("Category not found with id " + dto.getCategoryId()));
        book.setCategory(category);

        Set<Author> authors = new HashSet<>();
        if (dto.getAuthorIds() != null) {
            for (Integer authorId : dto.getAuthorIds()) {
                Author author = authorRepository.findById(authorId)
                        .orElseThrow(() -> new NotFoundException("Author not found with id " + authorId));
                authors.add(author);
            }
        }
        book.setAuthors(authors);

        return BookMapper.toDTO(bookRepository.save(book));
    }

    public void deleteBook(Integer id) {
        log.info("Deleting book with ID: {}", id);
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Book not found with id " + id));
        bookRepository.delete(book);
    }
}
