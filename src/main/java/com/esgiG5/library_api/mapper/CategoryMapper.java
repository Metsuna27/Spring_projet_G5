package com.esgiG5.library_api.mapper;

import com.esgiG5.library_api.dto.request.CategoryRequest;
import com.esgiG5.library_api.dto.response.CategoryMsg;
import com.esgiG5.library_api.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public CategoryMsg toMsg(Category category) {

        return new CategoryMsg(
                category.getId(),
                category.getName(),
                category.getDescription(),
                category.getBooks().stream()
                        .map(book -> new CategoryMsg.BookSummaryMsg(
                                book.getId(),
                                book.getTitle(),
                                book.getAuthor(),
                                book.getIsbn()
                        ))
                        .toList()
        );
    }

    public Category toEntity(CategoryRequest request) {

        Category category = new Category();

        category.setName(request.name());
        category.setDescription(request.description());

        return category;
    }

    public void updateEntity(
            Category category,
            CategoryRequest request) {

        category.setName(request.name());
        category.setDescription(request.description());
    }
}