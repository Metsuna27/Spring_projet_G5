package com.esgiG5.library_api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Pattern;

public class CreateBook {
    
    @NotBlank(message = "Le titre est obligatoire")
    @Size(max = 255, message = "Le titre doit contenir entre 1 et 255 caractères")
    private String title;
    
    @NotBlank(message = "L'auteur est obligatoire")
    @Size(max = 255, message = "L'auteur doit contenir entre 1 et 255 caractères")
    private String author;
    

    @Pattern(regexp = "[0-9]{13}", message = "L'ISBN doit contenir exactement 13 chiffres")
    private String isbn;
    
    @NotNull(message = "L'identifiant de la catégorie est obligatoire")
    @Positive(message = "L'identifiant de la catégorie doit être positif")
    private Long categoryId;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

}
