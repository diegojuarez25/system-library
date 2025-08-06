import { Component, type OnInit } from "@angular/core"
import type { LibroService } from "../../services/libro.service"
import type { PrestamoService } from "../../services/prestamo.service"
import type { Libro } from "../../models/libro.model"
import type { Prestamo } from "../../models/prestamo.model"

@Component({
  selector: "app-dashboard",
  templateUrl: "./dashboard.component.html",
  styleUrls: ["./dashboard.component.css"],
})
export class DashboardComponent implements OnInit {
  totalLibros = 0
  librosDisponibles = 0
  prestamosActivos = 0
  prestamosVencidos = 0

  librosRecientes: Libro[] = []
  prestamosRecientes: Prestamo[] = []
  prestamosVencidosList: Prestamo[] = []

  loading = true

  constructor(
    private libroService: LibroService,
    private prestamoService: PrestamoService,
  ) {}

  ngOnInit(): void {
    this.cargarDashboard()
  }

  cargarDashboard(): void {
    this.loading = true

    // Cargar estadísticas de libros
    this.libroService.obtenerTodosLosLibros().subscribe({
      next: (libros) => {
        this.totalLibros = libros.length
        this.librosDisponibles = libros.filter((l) => l.cantidadDisponible && l.cantidadDisponible > 0).length
        this.librosRecientes = libros.slice(0, 5)
      },
      error: (error) => console.error("Error al cargar libros:", error),
    })

    // Cargar estadísticas de préstamos
    this.prestamoService.obtenerPrestamosActivos().subscribe({
      next: (prestamos) => {
        this.prestamosActivos = prestamos.length
        this.prestamosRecientes = prestamos.slice(0, 5)
      },
      error: (error) => console.error("Error al cargar préstamos activos:", error),
    })

    // Cargar préstamos vencidos
    this.prestamoService.obtenerPrestamosVencidos().subscribe({
      next: (prestamos) => {
        this.prestamosVencidos = prestamos.length
        this.prestamosVencidosList = prestamos.slice(0, 5)
        this.loading = false
      },
      error: (error) => {
        console.error("Error al cargar préstamos vencidos:", error)
        this.loading = false
      },
    })
  }
}
