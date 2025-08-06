package com.biblioteca.dto;

import lombok.Data;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
public class PrestamoRequest {
    @NotNull(message = "El ID del libro es requerido")
    private Long libroId;
    
    @NotNull(message = "El ID del estudiante es requerido")
    private Long estudianteId;
    
    @NotNull(message = "La fecha de devolución esperada es requerida")
    private LocalDate fechaDevolucionEsperada;
    
    private String observaciones;
}
