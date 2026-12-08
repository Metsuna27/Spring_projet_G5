package com.esgiG5.library_api.dto.response;

public class BookMsg {
    
    private final Long id;

    private final String author;

    private final String title;

    private final String isbn;

    private final Long categoryId;

    public BookMsg(Long id, String author, String title, String isbn, Long categoryId) {
        this.id = id;
        this.author = author;
        this.title = title;
        this.isbn = isbn;
        this.categoryId = categoryId;
    }

    public Long getId() {
        return id;
    }

    public String getAuthor() {
        return author;
    }

    public String getTitle() {
        return title;
    }

    public String getIsbn() {
        return isbn;
    }

    public Long getCategoryId() {
        return categoryId;
    }
}
