package com.esgiG5.library_api.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
public class UpdateBookCategory {
    
    @NotNull(message = "L'identifiant de la catégorie est obligatoire")
    @Positive(message = "L'identifiant de la catégorie doit être positif")
    private Long categoryId;

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
}
