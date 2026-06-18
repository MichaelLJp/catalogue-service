package com.relatos.catalogue_service.controller;

import com.relatos.catalogue_service.dto.BookRequest;
import com.relatos.catalogue_service.model.Book;
import com.relatos.catalogue_service.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService service;

    @GetMapping
    public List<Book> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Book> create(@Valid @RequestBody BookRequest request) {
        Book book = service.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> update(@PathVariable Long id, @Valid @RequestBody BookRequest request) {
        Book book = service.update(id, request);
        return ResponseEntity.ok(book);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<Book> partialUpdate(@PathVariable Long id, @RequestBody BookRequest request) {
        Book book = service.partialUpdate(id, request);
        return ResponseEntity.ok(book);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public List<Book> search(
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) String autor,
            @RequestParam(required = false) String genero,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String isbn,
            @RequestParam(required = false) Integer publicacion,
            @RequestParam(required = false) Double valoracion,
            @RequestParam(required = false) Boolean visible) {

        String generoFiltro = genero != null ? genero : categoria;
        return service.search(titulo, autor, generoFiltro, isbn, publicacion, valoracion, visible);
    }


}