export interface Prestamo {
  id?: number
  libroId: number
  estudianteId: number
  fechaPrestamo?: Date
  fechaDevolucionEsperada: Date
  fechaDevolucionReal?: Date
  estado?: string
  observaciones?: string
  tituloLibro?: string
  autorLibro?: string
  nombreEstudiante?: string
  codigoEstudiante?: string
}

export interface PrestamoRequest {
  libroId: number
  estudianteId: number
  fechaDevolucionEsperada: Date
  observaciones?: string
}

export interface DevolucionRequest {
  prestamoId: number
  observaciones?: string
}
