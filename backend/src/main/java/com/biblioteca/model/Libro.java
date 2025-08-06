package com.biblioteca.model;

import lombok.Data;
import java.time.LocalDate;

@Data
public class Libro {
    private Long id;
    private String titulo;
    private String autor;
    private String isbn;
    private String editorial;
    private Integer anioPublicacion;
    private String categoria;
    private LocalDate fechaRegistro;
    
    // Campos adicionales para consultas con JOIN
    private Integer cantidadTotal;
    private Integer cantidadDisponible;
    private Integer cantidadPrestada;
    private String ubicacion;
}
