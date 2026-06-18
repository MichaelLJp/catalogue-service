package com.relatos.catalogue_service.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookRequest {

    @NotBlank(message = "El título es obligatorio")
    private String titulo;

    @NotBlank(message = "El autor es obligatorio")
    private String autor;

    private String genero;
    private String idioma;

    @Size(max = 2000)
    private String descripcion;

    @Positive(message = "El precio debe ser mayor a 0")
    private BigDecimal precioCop;

    private String formato;
    private Integer stock;
    private Integer publicacion;
    private String isbn;

    @Min(1) @Max(5)
    private Double valoracion;

    private Boolean visible;
}