package com.biblioteca.mapper;

import com.biblioteca.model.Prestamo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PrestamoMapper {
    List<Prestamo> findAll();
    List<Prestamo> findAllWithDetails();
    Prestamo findById(@Param("id") Long id);
    Prestamo findByIdWithDetails(@Param("id") Long id);
    List<Prestamo> findByEstudiante(@Param("estudianteId") Long estudianteId);
    List<Prestamo> findByLibro(@Param("libroId") Long libroId);
    List<Prestamo> findByEstado(@Param("estado") String estado);
    List<Prestamo> findVencidos();
    void insert(Prestamo prestamo);
    void update(Prestamo prestamo);
    void delete(@Param("id") Long id);
}
