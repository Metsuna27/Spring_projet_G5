package com.esgiG5.library_api.service;

import jakarta.transaction.Transactional;
import com.esgiG5.library_api.mapper.BookMapper;
import com.esgiG5.library_api.exception.ResourceNotFoundException;
import com.esgiG5.library_api.repository.BookRepository;
import com.esgiG5.library_api.repository.CategoryRepository;
import com.esgiG5.library_api.entity.Book;
import com.esgiG5.library_api.entity.Category;
import com.esgiG5.library_api.dto.request.CreateBook;
import com.esgiG5.library_api.dto.request.UpdateBookCategory;
import com.esgiG5.library_api.dto.response.BookMsg;
import org.springframework.stereotype.Service;

@Service 
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;
    private final BookMapper bookMapper;

    public BookService(BookRepository bookRepository, CategoryRepository categoryRepository, BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.categoryRepository = categoryRepository;
        this.bookMapper = bookMapper;
    }

    public BookMsg createBook(CreateBook createBook) {
        Category category = categoryRepository.findById(createBook.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Catégorie non trouvée"));
            
        Book book = new Book();
        book.setAuthor(createBook.getAuthor());
        book.setTitle(createBook.getTitle());
        book.setIsbn(createBook.getIsbn());
        book.setCategory(category);

        Book savedBook = bookRepository.save(book);

        return bookMapper.toMsg(savedBook);
    }

    public BookMsg updateBookCategory(Long id, UpdateBookCategory updateBookCategory) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livre non trouvé"));

        Category category = categoryRepository.findById(updateBookCategory.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Catégorie non trouvée"));

        book.setCategory(category);

        Book savedBook = bookRepository.save(book);

        return bookMapper.toMsg(savedBook);
    }

    public BookMsg unlinkBookCategory(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livre non trouvé"));

        book.setCategory(null);

        Book savedBook = bookRepository.save(book);

        return bookMapper.toMsg(savedBook);
    } 

}
