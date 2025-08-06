package com.biblioteca.dto;

import lombok.Data;
import javax.validation.constraints.NotNull;

@Data
public class DevolucionRequest {
    @NotNull(message = "El ID del préstamo es requerido")
    private Long prestamoId;
    
    private String observaciones;
}
