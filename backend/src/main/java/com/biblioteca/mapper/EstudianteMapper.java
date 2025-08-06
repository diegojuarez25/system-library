package com.biblioteca.mapper;

import com.biblioteca.model.Estudiante;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface EstudianteMapper {
    List<Estudiante> findAll();
    Estudiante findById(@Param("id") Long id);
    Estudiante findByCodigo(@Param("codigo") String codigo);
    List<Estudiante> findByNombre(@Param("nombre") String nombre);
    void insert(Estudiante estudiante);
    void update(Estudiante estudiante);
    void delete(@Param("id") Long id);
}
