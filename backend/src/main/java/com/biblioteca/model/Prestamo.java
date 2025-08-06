package com.biblioteca.model;

import lombok.Data;
import java.time.LocalDate;

@Data
public class Prestamo {
    private Long id;
    private Long libroId;
    private Long estudianteId;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucionEsperada;
    private LocalDate fechaDevolucionReal;
    private String estado;
    private String observaciones;
    
    // Campos adicionales para consultas con JOIN
    private String tituloLibro;
    private String autorLibro;
    private String nombreEstudiante;
    private String codigoEstudiante;
}
