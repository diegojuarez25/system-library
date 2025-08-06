package com.biblioteca.service;

import com.biblioteca.mapper.LibroMapper;
import com.biblioteca.mapper.InventarioMapper;
import com.biblioteca.model.Libro;
import com.biblioteca.model.Inventario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class LibroService {

    @Autowired
    private LibroMapper libroMapper;

    @Autowired
    private InventarioMapper inventarioMapper;

    public List<Libro> obtenerTodosLosLibros() {
        return libroMapper.findAllWithInventory();
    }

    public Libro obtenerLibroPorId(Long id) {
        return libroMapper.findByIdWithInventory(id);
    }

    public List<Libro> buscarLibrosPorTitulo(String titulo) {
        return libroMapper.findByTitulo(titulo);
    }

    public List<Libro> buscarLibrosPorAutor(String autor) {
        return libroMapper.findByAutor(autor);
    }

    public List<Libro> buscarLibrosPorCategoria(String categoria) {
        return libroMapper.findByCategoria(categoria);
    }

    public Libro crearLibro(Libro libro) {
        libroMapper.insert(libro);
        
        // Crear registro de inventario inicial
        Inventario inventario = new Inventario();
        inventario.setLibroId(libro.getId());
        inventario.setCantidadTotal(0);
        inventario.setCantidadDisponible(0);
        inventario.setCantidadPrestada(0);
        inventario.setUbicacion("Por asignar");
        inventarioMapper.insert(inventario);
        
        return obtenerLibroPorId(libro.getId());
    }

    public Libro actualizarLibro(Long id, Libro libro) {
        libro.setId(id);
        libroMapper.update(libro);
        return obtenerLibroPorId(id);
    }

    public void eliminarLibro(Long id) {
        // Verificar que no tenga préstamos activos
        Libro libro = obtenerLibroPorId(id);
        if (libro != null && libro.getCantidadPrestada() > 0) {
            throw new RuntimeException("No se puede eliminar el libro porque tiene préstamos activos");
        }
        
        // Eliminar inventario primero
        Inventario inventario = inventarioMapper.findByLibroId(id);
        if (inventario != null) {
            inventarioMapper.delete(inventario.getId());
        }
        
        libroMapper.delete(id);
    }

    public void actualizarInventario(Long libroId, Integer cantidadTotal, String ubicacion) {
        Inventario inventario = inventarioMapper.findByLibroId(libroId);
        if (inventario != null) {
            inventario.setCantidadTotal(cantidadTotal);
            inventario.setCantidadDisponible(cantidadTotal - inventario.getCantidadPrestada());
            inventario.setUbicacion(ubicacion);
            inventarioMapper.update(inventario);
        }
    }
}
