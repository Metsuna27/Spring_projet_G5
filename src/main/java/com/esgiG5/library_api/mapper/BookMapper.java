package com.esgiG5.library_api.mapper;

import org.springframework.stereotype.Component;
import com.esgiG5.library_api.entity.Book;
import com.esgiG5.library_api.dto.response.BookMsg;

@Component 
public class BookMapper {
    public BookMsg toMsg(Book book) {
        return new BookMsg(
            book.getId(), 
            book.getAuthor(), 
            book.getTitle(), 
            book.getIsbn(), 
            book.getCategory()!= null 
                ? book.getCategory().getId() 
                : null
        );
    }
}
