package com.relatos.catalogue_service.service;

import com.relatos.catalogue_service.dto.BookRequest;
import com.relatos.catalogue_service.exception.BookNotFoundException;
import com.relatos.catalogue_service.model.Book;
import com.relatos.catalogue_service.repository.BookRepository;
import com.relatos.catalogue_service.repository.BookSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository repository;

    public List<Book> findAll() {
        return repository.findAll(
                BookSpecification.search(null, null, null, null, null, null, true));
    }

    public Book findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    public Book save(BookRequest request) {
        Book book = Book.builder()
                .titulo(request.getTitulo())
                .autor(request.getAutor())
                .genero(request.getGenero())
                .idioma(request.getIdioma() != null ? request.getIdioma() : "Español")
                .descripcion(request.getDescripcion())
                .precioCop(request.getPrecioCop())
                .formato(request.getFormato() != null ? request.getFormato() : "Físico")
                .stock(request.getStock() != null ? request.getStock() : 0)
                .publicacion(request.getPublicacion())
                .isbn(request.getIsbn())
                .valoracion(request.getValoracion())
                .visible(request.getVisible() != null ? request.getVisible() : true)
                .build();

        return repository.save(book);
    }

    public Book update(Long id, BookRequest request) {
        Book book = findById(id);

        book.setTitulo(request.getTitulo());
        book.setAutor(request.getAutor());
        book.setGenero(request.getGenero());
        book.setIdioma(request.getIdioma());
        book.setDescripcion(request.getDescripcion());
        book.setPrecioCop(request.getPrecioCop());
        book.setFormato(request.getFormato());
        book.setStock(request.getStock());
        book.setPublicacion(request.getPublicacion());
        book.setIsbn(request.getIsbn());
        book.setValoracion(request.getValoracion());
        if (request.getVisible() != null) {
            book.setVisible(request.getVisible());
        }
        return repository.save(book);
    }

    public Book partialUpdate(Long id, BookRequest request) {
        Book book = findById(id);

        if (request.getTitulo() != null) book.setTitulo(request.getTitulo());
        if (request.getAutor() != null) book.setAutor(request.getAutor());
        if (request.getGenero() != null) book.setGenero(request.getGenero());
        if (request.getIdioma() != null) book.setIdioma(request.getIdioma());
        if (request.getDescripcion() != null) book.setDescripcion(request.getDescripcion());
        if (request.getPrecioCop() != null) book.setPrecioCop(request.getPrecioCop());
        if (request.getFormato() != null) book.setFormato(request.getFormato());
        if (request.getStock() != null) book.setStock(request.getStock());
        if (request.getPublicacion() != null) book.setPublicacion(request.getPublicacion());
        if (request.getIsbn() != null) book.setIsbn(request.getIsbn());
        if (request.getValoracion() != null) book.setValoracion(request.getValoracion());
        if (request.getVisible() != null) {
            book.setVisible(request.getVisible());
        }
        return repository.save(book);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new BookNotFoundException(id);
        }
        repository.deleteById(id);
    }

    public List<Book> search(
            String titulo,
            String autor,
            String genero,
            String isbn,
            Integer publicacion,
            Double valoracion,
            Boolean visible) {

        boolean hasFilter = isNotBlank(titulo) || isNotBlank(autor) || isNotBlank(genero)
                || isNotBlank(isbn) || publicacion != null || valoracion != null || visible != null;

        if (!hasFilter) {
            return repository.findAll(
                    BookSpecification.search(null, null, null, null, null, null, true));
        }

        Specification<Book> spec = BookSpecification.search(
                titulo, autor, genero, isbn, publicacion, valoracion, visible);
        return repository.findAll(spec);
    }

    private boolean isNotBlank(String value) {
        return value != null && !value.isBlank();
    }
}
