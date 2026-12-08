package com.esgiG5.library_api.integration;

import com.esgiG5.library_api.dto.request.CategoryRequest;
import com.esgiG5.library_api.dto.response.CategoryMsg;
import com.esgiG5.library_api.entity.Book;
import com.esgiG5.library_api.entity.Category;
import com.esgiG5.library_api.repository.CategoryRepository;
import com.esgiG5.library_api.service.CategoryService;

import jakarta.persistence.EntityManager;

import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = {
        "spring.jpa.properties.hibernate.generate_statistics=true"
})
@Transactional
class CategoryIntegrationTest {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private EntityManager entityManager;

    private Category createCategoryWithBooks(
            String name, int numberOfBooks) {

        Category category = new Category();
        category.setName(name);
        category.setDescription("Integration test");

        entityManager.persist(category);

        for (int i = 0; i < numberOfBooks; i++) {

            Book book = new Book();

            book.setTitle("Book " + i);
            book.setAuthor("Test author");
            book.setCategory(category);

            entityManager.persist(book);

            category.getBooks().add(book);
        }

        entityManager.flush();

        return category;
    }

    @Test
    void shouldCreateCategoryInDatabase() {

        CategoryRequest request = new CategoryRequest(
                "Integration test",
                "Test description"
        );

        CategoryMsg result = categoryService.create(request);

        entityManager.flush();
        entityManager.clear();

        assertNotNull(result.id());

        Category savedCategory = categoryRepository
                .findById(result.id())
                .orElseThrow();

        assertEquals(
                "Integration test",
                savedCategory.getName()
        );
    }

    @Test
    void shouldLoadCategoryWithBooks() {

        Category category = createCategoryWithBooks(
                "Science", 3
        );

        Long categoryId = category.getId();

        entityManager.clear();

        CategoryMsg result = categoryService.findById(
                categoryId
        );

        assertEquals("Science", result.name());
        assertEquals(3, result.books().size());
    }

    @Test
    void shouldDeleteCategoryAndAssociatedBooks() {

        Category category = createCategoryWithBooks(
                "Category to delete", 3
        );

        Long categoryId = category.getId();

        List<Long> bookIds = category.getBooks()
                .stream()
                .map(Book::getId)
                .toList();

        entityManager.clear();

        categoryService.delete(categoryId);

        entityManager.flush();
        entityManager.clear();

        assertFalse(
                categoryRepository.existsById(categoryId)
        );

        for (Long bookId : bookIds) {
            assertNull(
                    entityManager.find(Book.class, bookId)
            );
        }
    }

    @Test
    void shouldLoadAllCategoriesWithoutNPlusOne() {

        createCategoryWithBooks("Test category A", 3);
        createCategoryWithBooks("Test category B", 3);
        createCategoryWithBooks("Test category C", 3);

        entityManager.flush();
        entityManager.clear();

        Statistics statistics = entityManager
                .getEntityManagerFactory()
                .unwrap(SessionFactory.class)
                .getStatistics();

        statistics.clear();

        List<CategoryMsg> categories =
                categoryService.findAll();

        long queryCount =
                statistics.getPrepareStatementCount();

        assertTrue(categories.size() >= 3);

        assertEquals(
                1L,
                queryCount,
                "Categories and books should be loaded with one SQL statement"
        );
    }
}