export interface Libro {
  id?: number
  titulo: string
  autor: string
  isbn?: string
  editorial?: string
  anioPublicacion?: number
  categoria?: string
  fechaRegistro?: Date
  cantidadTotal?: number
  cantidadDisponible?: number
  cantidadPrestada?: number
  ubicacion?: string
}
