import { Component, type OnInit } from "@angular/core"
import type { LibroService } from "../../services/libro.service"
import type { Libro } from "../../models/libro.model"

@Component({
  selector: "app-libro-list",
  templateUrl: "./libro-list.component.html",
  styleUrls: ["./libro-list.component.css"],
})
export class LibroListComponent implements OnInit {
  libros: Libro[] = []
  filtroTitulo = ""
  filtroAutor = ""
  filtroCategoria = ""
  loading = false

  constructor(private libroService: LibroService) {}

  ngOnInit(): void {
    this.cargarLibros()
  }

  cargarLibros(): void {
    this.loading = true
    this.libroService.obtenerTodosLosLibros().subscribe({
      next: (libros) => {
        this.libros = libros
        this.loading = false
      },
      error: (error) => {
        console.error("Error al cargar libros:", error)
        this.loading = false
      },
    })
  }

  buscarPorTitulo(): void {
    if (this.filtroTitulo.trim()) {
      this.loading = true
      this.libroService.buscarPorTitulo(this.filtroTitulo).subscribe({
        next: (libros) => {
          this.libros = libros
          this.loading = false
        },
        error: (error) => {
          console.error("Error en búsqueda:", error)
          this.loading = false
        },
      })
    } else {
      this.cargarLibros()
    }
  }

  buscarPorAutor(): void {
    if (this.filtroAutor.trim()) {
      this.loading = true
      this.libroService.buscarPorAutor(this.filtroAutor).subscribe({
        next: (libros) => {
          this.libros = libros
          this.loading = false
        },
        error: (error) => {
          console.error("Error en búsqueda:", error)
          this.loading = false
        },
      })
    } else {
      this.cargarLibros()
    }
  }

  limpiarFiltros(): void {
    this.filtroTitulo = ""
    this.filtroAutor = ""
    this.filtroCategoria = ""
    this.cargarLibros()
  }

  eliminarLibro(id: number): void {
    if (confirm("¿Está seguro de que desea eliminar este libro?")) {
      this.libroService.eliminarLibro(id).subscribe({
        next: () => {
          this.cargarLibros()
        },
        error: (error) => {
          console.error("Error al eliminar libro:", error)
          alert("Error al eliminar el libro. Puede que tenga préstamos activos.")
        },
      })
    }
  }

  getEstadoDisponibilidad(libro: Libro): string {
    if (!libro.cantidadTotal || libro.cantidadTotal === 0) {
      return "Sin inventario"
    }
    if (libro.cantidadDisponible && libro.cantidadDisponible > 0) {
      return "Disponible"
    }
    return "No disponible"
  }

  getClaseEstado(libro: Libro): string {
    const estado = this.getEstadoDisponibilidad(libro)
    switch (estado) {
      case "Disponible":
        return "badge bg-success"
      case "No disponible":
        return "badge bg-danger"
      default:
        return "badge bg-warning"
    }
  }
}
