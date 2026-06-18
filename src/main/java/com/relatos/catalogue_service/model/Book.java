package com.relatos.catalogue_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "books")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Column(nullable = false, length = 300)
    private String titulo;

    @NotBlank(message = "El autor es obligatorio")
    @Column(nullable = false, length = 200)
    private String autor;

    @Column(length = 100)
    private String genero;

    @Column(length = 50)
    private String idioma;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Positive
    @Column(name = "precio_cop", precision = 12, scale = 2)
    private BigDecimal precioCop;

    @Column(length = 50)
    private String formato;

    @Min(0)
    private Integer stock = 0;

    private Integer publicacion;           // Año de publicación

    @Column(unique = true, length = 20)
    private String isbn;

    @Min(1) @Max(5)
    private Double valoracion;

    @Column(nullable = false)
    private boolean visible = true;
}