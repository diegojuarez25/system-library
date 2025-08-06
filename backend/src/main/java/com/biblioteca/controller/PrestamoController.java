package com.biblioteca.controller;

import com.biblioteca.dto.PrestamoRequest;
import com.biblioteca.dto.DevolucionRequest;
import com.biblioteca.model.Prestamo;
import com.biblioteca.service.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/prestamos")
@CrossOrigin(origins = "http://localhost:4200")
public class PrestamoController {

    @Autowired
    private PrestamoService prestamoService;

    @GetMapping
    public ResponseEntity<List<Prestamo>> obtenerTodosLosPrestamos() {
        List<Prestamo> prestamos = prestamoService.obtenerTodosLosPrestamos();
        return ResponseEntity.ok(prestamos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Prestamo> obtenerPrestamoPorId(@PathVariable Long id) {
        Prestamo prestamo = prestamoService.obtenerPrestamoPorId(id);
        if (prestamo != null) {
            return ResponseEntity.ok(prestamo);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/estudiante/{estudianteId}")
    public ResponseEntity<List<Prestamo>> obtenerPrestamosPorEstudiante(@PathVariable Long estudianteId) {
        List<Prestamo> prestamos = prestamoService.obtenerPrestamosPorEstudiante(estudianteId);
        return ResponseEntity.ok(prestamos);
    }

    @GetMapping("/libro/{libroId}")
    public ResponseEntity<List<Prestamo>> obtenerPrestamosPorLibro(@PathVariable Long libroId) {
        List<Prestamo> prestamos = prestamoService.obtenerPrestamosPorLibro(libroId);
        return ResponseEntity.ok(prestamos);
    }

    @GetMapping("/activos")
    public ResponseEntity<List<Prestamo>> obtenerPrestamosActivos() {
        List<Prestamo> prestamos = prestamoService.obtenerPrestamosActivos();
        return ResponseEntity.ok(prestamos);
    }

    @GetMapping("/vencidos")
    public ResponseEntity<List<Prestamo>> obtenerPrestamosVencidos() {
        List<Prestamo> prestamos = prestamoService.obtenerPrestamosVencidos();
        return ResponseEntity.ok(prestamos);
    }

    @PostMapping
    public ResponseEntity<Prestamo> crearPrestamo(@Valid @RequestBody PrestamoRequest request) {
        try {
            Prestamo prestamo = prestamoService.crearPrestamo(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(prestamo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/devolver")
    public ResponseEntity<Prestamo> devolverLibro(@Valid @RequestBody DevolucionRequest request) {
        try {
            Prestamo prestamo = prestamoService.devolverLibro(request);
            return ResponseEntity.ok(prestamo);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}/marcar-vencido")
    public ResponseEntity<Void> marcarComoVencido(@PathVariable Long id) {
        try {
            prestamoService.marcarComoVencido(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
