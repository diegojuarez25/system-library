package com.biblioteca.model;

import lombok.Data;
import java.time.LocalDate;

@Data
public class Estudiante {
    private Long id;
    private String codigoEstudiante;
    private String nombres;
    private String apellidos;
    private String email;
    private String telefono;
    private LocalDate fechaRegistro;
}
