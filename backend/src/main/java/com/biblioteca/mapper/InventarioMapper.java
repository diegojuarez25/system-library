package com.biblioteca.mapper;

import com.biblioteca.model.Inventario;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface InventarioMapper {
    List<Inventario> findAll();
    Inventario findById(@Param("id") Long id);
    Inventario findByLibroId(@Param("libroId") Long libroId);
    void insert(Inventario inventario);
    void update(Inventario inventario);
    void updateCantidades(@Param("libroId") Long libroId, 
                         @Param("cantidadDisponible") Integer cantidadDisponible,
                         @Param("cantidadPrestada") Integer cantidadPrestada);
    void delete(@Param("id") Long id);
}
