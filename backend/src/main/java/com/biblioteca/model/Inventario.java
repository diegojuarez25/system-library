package com.biblioteca.model;

import lombok.Data;

@Data
public class Inventario {
    private Long id;
    private Long libroId;
    private Integer cantidadTotal;
    private Integer cantidadDisponible;
    private Integer cantidadPrestada;
    private String ubicacion;
}
