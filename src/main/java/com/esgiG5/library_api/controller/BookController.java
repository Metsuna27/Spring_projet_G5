package com.esgiG5.library_api.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.esgiG5.library_api.service.BookService;
import com.esgiG5.library_api.dto.response.BookMsg;
import com.esgiG5.library_api.dto.request.CreateBook;
import com.esgiG5.library_api.dto.request.UpdateBookCategory;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponses;


@RestController
@RequestMapping("/api/books")
@Tag(name = "Livres", description = "API pour gérer les livres")
public class BookController {
    
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    @Operation(summary = "Créer un livre et l'associer à une catégorie")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Livre créé avec succès"),
        @ApiResponse(responseCode = "400", description = "Requête invalide"),
        @ApiResponse(responseCode = "404", description = "Catégorie non trouvée"),
        @ApiResponse(responseCode = "409", description = "Conflit de données")
    }) 
    public ResponseEntity<BookMsg> createBook(@Valid @RequestBody CreateBook createBook) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.createBook(createBook));
    }
    @PutMapping("/{id}/category")
    @Operation(summary = "Mettre à jour la catégorie d'un livre")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Catégorie du livre mise à jour avec succès"),
        @ApiResponse(responseCode = "400", description = "Requête invalide"),
        @ApiResponse(responseCode = "404", description = "Livre ou catégorie non trouvée")
    })
    public ResponseEntity<BookMsg> updateBookCategory(@PathVariable Long id, @Valid @RequestBody UpdateBookCategory updateBookCategory) {
        return ResponseEntity.status(HttpStatus.OK).body(bookService.updateBookCategory(id, updateBookCategory));
    }

    @DeleteMapping("/{id}/category")
    @Operation(summary = "Dissocier la catégorie d'un livre")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Catégorie du livre dissociée avec succès"),
        @ApiResponse(responseCode = "400", description = "Requête invalide"),
        @ApiResponse(responseCode = "404", description = "Livre non trouvé")
    })
    public ResponseEntity<BookMsg> unlinkBookCategory(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(bookService.unlinkBookCategory(id));
    }

}
