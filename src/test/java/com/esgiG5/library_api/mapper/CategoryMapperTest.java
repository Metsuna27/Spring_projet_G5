package com.esgiG5.library_api.mapper;

import com.esgiG5.library_api.dto.request.CategoryRequest;
import com.esgiG5.library_api.dto.response.CategoryMsg;
import com.esgiG5.library_api.entity.Category;
import com.esgiG5.library_api.entity.Book;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CategoryMapperTest {

    private final CategoryMapper mapper = new CategoryMapper();

    @Test
    void shouldConvertRequestToEntity() {

        CategoryRequest request = new CategoryRequest(
                "Informatique",
                "Livres de programmation"
        );

        Category category = mapper.toEntity(request);

        assertEquals("Informatique", category.getName());
        assertEquals("Livres de programmation",
                category.getDescription());
        assertNull(category.getId());
    }

    @Test
    void shouldConvertEntityToMsg() {

        Category category = new Category();
        category.setName("Informatique");
        category.setDescription("Programmation");

        CategoryMsg msg = mapper.toMsg(category);

        assertEquals("Informatique", msg.name());
        assertEquals("Programmation", msg.description());
        assertTrue(msg.books().isEmpty());
    }

    @Test
    void shouldConvertAssociatedBooks() {

        Category category = new Category();
        category.setName("Informatique");

        Book book = new Book();
        book.setTitle("Clean Code");
        book.setAuthor("Robert C. Martin");
        book.setIsbn("9780132350884");
        book.setCategory(category);

        category.getBooks().add(book);

        CategoryMsg msg = mapper.toMsg(category);

        assertEquals(1, msg.books().size());
        assertEquals("Clean Code", msg.books().getFirst().title());
        assertEquals("Robert C. Martin",
                msg.books().getFirst().author());
        assertEquals("9780132350884",
                msg.books().getFirst().isbn());
    }

    @Test
    void shouldUpdateExistingEntity() {

        Category category = new Category();
        category.setName("Ancien nom");

        Book book = new Book();
        book.setCategory(category);
        category.getBooks().add(book);

        CategoryRequest request = new CategoryRequest(
                "Nouveau nom",
                "Nouvelle description"
        );

        mapper.updateEntity(category, request);

        assertEquals("Nouveau nom", category.getName());
        assertEquals("Nouvelle description",
                category.getDescription());
        assertEquals(1, category.getBooks().size());
        assertSame(book, category.getBooks().getFirst());
    }
}