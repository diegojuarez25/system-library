package com.biblioteca.mapper;

import com.biblioteca.model.Libro;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface LibroMapper {
    List<Libro> findAll();
    List<Libro> findAllWithInventory();
    Libro findById(@Param("id") Long id);
    Libro findByIdWithInventory(@Param("id") Long id);
    List<Libro> findByTitulo(@Param("titulo") String titulo);
    List<Libro> findByAutor(@Param("autor") String autor);
    List<Libro> findByCategoria(@Param("categoria") String categoria);
    void insert(Libro libro);
    void update(Libro libro);
    void delete(@Param("id") Long id);
}
