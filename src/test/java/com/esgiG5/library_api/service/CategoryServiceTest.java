package com.esgiG5.library_api.service;

import com.esgiG5.library_api.dto.request.CategoryRequest;
import com.esgiG5.library_api.dto.response.CategoryMsg;
import com.esgiG5.library_api.entity.Category;
import com.esgiG5.library_api.exception.ResourceNotFoundException;
import com.esgiG5.library_api.mapper.CategoryMapper;
import com.esgiG5.library_api.repository.CategoryRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    private CategoryService categoryService;

    @BeforeEach
    void setUp() {
        categoryService = new CategoryService(
                categoryRepository,
                new CategoryMapper()
        );
    }

    private Category createCategory() {

        Category category = new Category();
        category.setName("Informatique");
        category.setDescription("Livres de programmation");

        return category;
    }

    @Test
    void shouldFindAllCategories() {

        Category category = createCategory();

        when(categoryRepository.findAll())
                .thenReturn(List.of(category));

        List<CategoryMsg> result = categoryService.findAll();

        assertEquals(1, result.size());
        assertEquals("Informatique", result.getFirst().name());

        verify(categoryRepository).findAll();
    }

    @Test
    void shouldReturnEmptyList() {

        when(categoryRepository.findAll())
                .thenReturn(List.of());

        List<CategoryMsg> result = categoryService.findAll();

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldFindCategoryById() {

        Category category = createCategory();

        when(categoryRepository.findById(1L))
                .thenReturn(Optional.of(category));

        CategoryMsg result = categoryService.findById(1L);

        assertEquals("Informatique", result.name());
        assertEquals("Livres de programmation",
                result.description());
    }

    @Test
    void shouldThrowExceptionWhenCategoryNotFound() {

        when(categoryRepository.findById(99L))
                .thenReturn(Optional.empty());

        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> categoryService.findById(99L)
        );

        assertEquals(
                "Category not found with id: 99",
                exception.getMessage()
        );
    }

    @Test
    void shouldCreateCategory() {

        CategoryRequest request = new CategoryRequest(
                "Informatique",
                "Livres de programmation"
        );

        when(categoryRepository.save(any(Category.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        CategoryMsg result = categoryService.create(request);

        assertEquals("Informatique", result.name());
        assertEquals("Livres de programmation",
                result.description());
        assertTrue(result.books().isEmpty());

        verify(categoryRepository).save(any(Category.class));
    }

    @Test
    void shouldUpdateCategory() {

        Category category = createCategory();

        CategoryRequest request = new CategoryRequest(
                "Science",
                "Livres scientifiques"
        );

        when(categoryRepository.findById(1L))
                .thenReturn(Optional.of(category));

        when(categoryRepository.save(category))
                .thenReturn(category);

        CategoryMsg result = categoryService.update(1L, request);

        assertEquals("Science", result.name());
        assertEquals("Livres scientifiques",
                result.description());

        verify(categoryRepository).save(category);
    }

    @Test
    void shouldRejectUpdateWhenCategoryNotFound() {

        CategoryRequest request = new CategoryRequest(
                "Science",
                "Description"
        );

        when(categoryRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> categoryService.update(99L, request)
        );

        verify(categoryRepository, never())
                .save(any(Category.class));
    }

    @Test
    void shouldDeleteCategory() {

        Category category = createCategory();

        when(categoryRepository.findById(1L))
                .thenReturn(Optional.of(category));

        categoryService.delete(1L);

        verify(categoryRepository).delete(category);
    }

    @Test
    void shouldRejectDeleteWhenCategoryNotFound() {

        when(categoryRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> categoryService.delete(99L)
        );

        verify(categoryRepository, never())
                .delete(any(Category.class));
    }
}