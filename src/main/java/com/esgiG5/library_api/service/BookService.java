package com.esgiG5.library_api.service;

import com.esgiG5.library_api.repository.BookRepository;
import com.esgiG5.library_api.repository.CategoryRepository;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;

    public BookService(BookRepository bookRepository, CategoryRepository categoryRepository) {
        this.bookRepository = bookRepository;
        this.categoryRepository = categoryRepository;
    }
    
}
