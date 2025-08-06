import { Component, type OnInit } from "@angular/core"
import type { PrestamoService } from "../../services/prestamo.service"
import type { Prestamo, DevolucionRequest } from "../../models/prestamo.model"

@Component({
  selector: "app-prestamo-list",
  templateUrl: "./prestamo-list.component.html",
  styleUrls: ["./prestamo-list.component.css"],
})
export class PrestamoListComponent implements OnInit {
  prestamos: Prestamo[] = []
  filtroEstado = "TODOS"
  loading = false

  constructor(private prestamoService: PrestamoService) {}

  ngOnInit(): void {
    this.cargarPrestamos()
  }

  cargarPrestamos(): void {
    this.loading = true

    if (this.filtroEstado === "ACTIVO") {
      this.prestamoService.obtenerPrestamosActivos().subscribe({
        next: (prestamos) => {
          this.prestamos = prestamos
          this.loading = false
        },
        error: (error) => {
          console.error("Error al cargar préstamos:", error)
          this.loading = false
        },
      })
    } else if (this.filtroEstado === "VENCIDO") {
      this.prestamoService.obtenerPrestamosVencidos().subscribe({
        next: (prestamos) => {
          this.prestamos = prestamos
          this.loading = false
        },
        error: (error) => {
          console.error("Error al cargar préstamos:", error)
          this.loading = false
        },
      })
    } else {
      this.prestamoService.obtenerTodosLosPrestamos().subscribe({
        next: (prestamos) => {
          this.prestamos = prestamos
          this.loading = false
        },
        error: (error) => {
          console.error("Error al cargar préstamos:", error)
          this.loading = false
        },
      })
    }
  }

  devolverLibro(prestamo: Prestamo): void {
    if (confirm(`¿Confirma la devolución del libro "${prestamo.tituloLibro}"?`)) {
      const request: DevolucionRequest = {
        prestamoId: prestamo.id!,
        observaciones: "Devolución procesada desde el sistema",
      }

      this.prestamoService.devolverLibro(request).subscribe({
        next: () => {
          this.cargarPrestamos()
          alert("Libro devuelto exitosamente")
        },
        error: (error) => {
          console.error("Error al devolver libro:", error)
          alert("Error al procesar la devolución")
        },
      })
    }
  }

  marcarVencido(prestamo: Prestamo): void {
    if (confirm(`¿Marcar como vencido el préstamo de "${prestamo.tituloLibro}"?`)) {
      this.prestamoService.marcarComoVencido(prestamo.id!).subscribe({
        next: () => {
          this.cargarPrestamos()
        },
        error: (error) => {
          console.error("Error al marcar como vencido:", error)
        },
      })
    }
  }

  getClaseEstado(estado: string): string {
    switch (estado) {
      case "ACTIVO":
        return "badge bg-success"
      case "DEVUELTO":
        return "badge bg-primary"
      case "VENCIDO":
        return "badge bg-danger"
      default:
        return "badge bg-secondary"
    }
  }

  estaVencido(prestamo: Prestamo): boolean {
    if (!prestamo.fechaDevolucionEsperada || prestamo.estado !== "ACTIVO") {
      return false
    }
    const fechaEsperada = new Date(prestamo.fechaDevolucionEsperada)
    const hoy = new Date()
    return fechaEsperada < hoy
  }

  getDiasRestantes(prestamo: Prestamo): number {
    if (!prestamo.fechaDevolucionEsperada || prestamo.estado !== "ACTIVO") {
      return 0
    }
    const fechaEsperada = new Date(prestamo.fechaDevolucionEsperada)
    const hoy = new Date()
    const diferencia = fechaEsperada.getTime() - hoy.getTime()
    return Math.ceil(diferencia / (1000 * 3600 * 24))
  }
}
