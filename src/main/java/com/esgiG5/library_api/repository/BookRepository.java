package com.esgiG5.library_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.esgiG5.library_api.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
    
}
