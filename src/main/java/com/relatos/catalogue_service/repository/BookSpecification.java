package com.relatos.catalogue_service.repository;

import com.relatos.catalogue_service.model.Book;
import org.springframework.data.jpa.domain.Specification;

public final class BookSpecification {

    private BookSpecification() {
    }

    public static Specification<Book> search(
            String titulo,
            String autor,
            String genero,
            String isbn,
            Integer publicacion,
            Double valoracion,
            Boolean visible) {

        return (root, query, cb) -> {
            var predicates = cb.conjunction();

            if (titulo != null && !titulo.isBlank()) {
                predicates = cb.and(predicates,
                        cb.like(cb.lower(root.get("titulo")), "%" + titulo.toLowerCase().trim() + "%"));
            }
            if (autor != null && !autor.isBlank()) {
                predicates = cb.and(predicates,
                        cb.like(cb.lower(root.get("autor")), "%" + autor.toLowerCase().trim() + "%"));
            }
            if (genero != null && !genero.isBlank()) {
                predicates = cb.and(predicates,
                        cb.like(cb.lower(root.get("genero")), "%" + genero.toLowerCase().trim() + "%"));
            }
            if (isbn != null && !isbn.isBlank()) {
                predicates = cb.and(predicates, cb.equal(root.get("isbn"), isbn.trim()));
            }
            if (publicacion != null) {
                predicates = cb.and(predicates, cb.equal(root.get("publicacion"), publicacion));
            }
            if (valoracion != null) {
                predicates = cb.and(predicates, cb.equal(root.get("valoracion"), valoracion));
            }
            if (visible != null) {
                predicates = cb.and(predicates, cb.equal(root.get("visible"), visible));
            }

            return predicates;
        };
    }
}
