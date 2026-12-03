package com.esgiG5.library_api.dto.request;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CategoryRequestTest {

    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    @Test
    void shouldAcceptValidCategory() {

        CategoryRequest request = new CategoryRequest(
                "Informatique",
                "Livres de programmation"
        );

        assertTrue(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectEmptyName() {

        CategoryRequest request = new CategoryRequest(
                "",
                "Description"
        );

        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectNullName() {

        CategoryRequest request = new CategoryRequest(
                null,
                "Description"
        );

        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectBlankName() {

        CategoryRequest request = new CategoryRequest(
                "   ",
                "Description"
        );

        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectTooLongName() {

        CategoryRequest request = new CategoryRequest(
                "a".repeat(101),
                "Description"
        );

        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldRejectTooLongDescription() {

        CategoryRequest request = new CategoryRequest(
                "Informatique",
                "a".repeat(501)
        );

        assertFalse(validator.validate(request).isEmpty());
    }

    @Test
    void shouldAcceptNullDescription() {

        CategoryRequest request = new CategoryRequest(
                "Informatique",
                null
        );

        assertTrue(validator.validate(request).isEmpty());
    }
}