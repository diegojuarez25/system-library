package com.biblioteca.service;

import com.biblioteca.dto.PrestamoRequest;
import com.biblioteca.dto.DevolucionRequest;
import com.biblioteca.mapper.PrestamoMapper;
import com.biblioteca.mapper.InventarioMapper;
import com.biblioteca.model.Prestamo;
import com.biblioteca.model.Inventario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class PrestamoService {

    @Autowired
    private PrestamoMapper prestamoMapper;

    @Autowired
    private InventarioMapper inventarioMapper;

    public List<Prestamo> obtenerTodosLosPrestamos() {
        return prestamoMapper.findAllWithDetails();
    }

    public Prestamo obtenerPrestamoPorId(Long id) {
        return prestamoMapper.findByIdWithDetails(id);
    }

    public List<Prestamo> obtenerPrestamosPorEstudiante(Long estudianteId) {
        return prestamoMapper.findByEstudiante(estudianteId);
    }

    public List<Prestamo> obtenerPrestamosPorLibro(Long libroId) {
        return prestamoMapper.findByLibro(libroId);
    }

    public List<Prestamo> obtenerPrestamosActivos() {
        return prestamoMapper.findByEstado("ACTIVO");
    }

    public List<Prestamo> obtenerPrestamosVencidos() {
        return prestamoMapper.findVencidos();
    }

    public Prestamo crearPrestamo(PrestamoRequest request) {
        // Verificar disponibilidad del libro
        Inventario inventario = inventarioMapper.findByLibroId(request.getLibroId());
        if (inventario == null || inventario.getCantidadDisponible() <= 0) {
            throw new RuntimeException("El libro no está disponible para préstamo");
        }

        // Crear el préstamo
        Prestamo prestamo = new Prestamo();
        prestamo.setLibroId(request.getLibroId());
        prestamo.setEstudianteId(request.getEstudianteId());
        prestamo.setFechaDevolucionEsperada(request.getFechaDevolucionEsperada());
        prestamo.setObservaciones(request.getObservaciones());
        prestamo.setEstado("ACTIVO");
        prestamo.setFechaPrestamo(LocalDate.now());

        prestamoMapper.insert(prestamo);

        // Actualizar inventario
        inventarioMapper.updateCantidades(
            request.getLibroId(),
            inventario.getCantidadDisponible() - 1,
            inventario.getCantidadPrestada() + 1
        );

        return obtenerPrestamoPorId(prestamo.getId());
    }

    public Prestamo devolverLibro(DevolucionRequest request) {
        Prestamo prestamo = prestamoMapper.findById(request.getPrestamoId());
        if (prestamo == null) {
            throw new RuntimeException("Préstamo no encontrado");
        }

        if (!"ACTIVO".equals(prestamo.getEstado())) {
            throw new RuntimeException("El préstamo ya fue devuelto");
        }

        // Actualizar el préstamo
        prestamo.setFechaDevolucionReal(LocalDate.now());
        prestamo.setEstado("DEVUELTO");
        if (request.getObservaciones() != null) {
            prestamo.setObservaciones(request.getObservaciones());
        }

        prestamoMapper.update(prestamo);

        // Actualizar inventario
        Inventario inventario = inventarioMapper.findByLibroId(prestamo.getLibroId());
        if (inventario != null) {
            inventarioMapper.updateCantidades(
                prestamo.getLibroId(),
                inventario.getCantidadDisponible() + 1,
                inventario.getCantidadPrestada() - 1
            );
        }

        return obtenerPrestamoPorId(prestamo.getId());
    }

    public void marcarComoVencido(Long prestamoId) {
        Prestamo prestamo = prestamoMapper.findById(prestamoId);
        if (prestamo != null && "ACTIVO".equals(prestamo.getEstado())) {
            prestamo.setEstado("VENCIDO");
            prestamoMapper.update(prestamo);
        }
    }
}
