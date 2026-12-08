package com.esgiG5.library_api.controller;

import com.esgiG5.library_api.dto.request.CategoryRequest;
import com.esgiG5.library_api.dto.response.CategoryMsg;
import com.esgiG5.library_api.exception.ResourceNotFoundException;
import com.esgiG5.library_api.service.CategoryService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CategoryController.class)
class CategoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CategoryService categoryService;

    private CategoryMsg createCategoryMsg() {
        return new CategoryMsg(
                1L,
                "Informatique",
                "Livres de programmation",
                List.of()
        );
    }

    @Test
    void shouldGetAllCategories() throws Exception {

        when(categoryService.findAll())
                .thenReturn(List.of(createCategoryMsg()));

        mockMvc.perform(get("/api/categories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name")
                        .value("Informatique"));
    }

    @Test
    void shouldGetCategoryById() throws Exception {

        when(categoryService.findById(1L))
                .thenReturn(createCategoryMsg());

        mockMvc.perform(get("/api/categories/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name")
                        .value("Informatique"));
    }

    @Test
    void shouldReturn404WhenCategoryNotFound() throws Exception {

        when(categoryService.findById(999L))
                .thenThrow(new ResourceNotFoundException(
                        "Category not found with id: 999"
                ));

        mockMvc.perform(get("/api/categories/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void shouldCreateCategory() throws Exception {

        when(categoryService.create(any(CategoryRequest.class)))
                .thenReturn(createCategoryMsg());

        mockMvc.perform(post("/api/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Informatique",
                                    "description": "Livres de programmation"
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name")
                        .value("Informatique"));
    }

    @Test
    void shouldRejectInvalidCategory() throws Exception {

        mockMvc.perform(post("/api/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "",
                                    "description": "Description"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.details.name")
                        .value("Category name is required"));

        verifyNoInteractions(categoryService);
    }

    @Test
    void shouldUpdateCategory() throws Exception {

        CategoryMsg updatedCategory = new CategoryMsg(
                1L,
                "Science",
                "Livres scientifiques",
                List.of()
        );

        when(categoryService.update(
                eq(1L),
                any(CategoryRequest.class)))
                .thenReturn(updatedCategory);

        mockMvc.perform(put("/api/categories/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": "Science",
                                    "description": "Livres scientifiques"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Science"));
    }

    @Test
    void shouldRejectInvalidUpdate() throws Exception {

        mockMvc.perform(put("/api/categories/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                    "name": ""
                                }
                                """))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(categoryService);
    }

    @Test
    void shouldDeleteCategory() throws Exception {

        mockMvc.perform(delete("/api/categories/1"))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));

        verify(categoryService).delete(1L);
    }

    @Test
    void shouldReturn404WhenDeletingUnknownCategory()
            throws Exception {

        doThrow(new ResourceNotFoundException(
                "Category not found with id: 999"
        )).when(categoryService).delete(999L);

        mockMvc.perform(delete("/api/categories/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}