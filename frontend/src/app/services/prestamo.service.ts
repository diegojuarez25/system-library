import { Injectable } from "@angular/core"
import type { HttpClient } from "@angular/common/http"
import type { Observable } from "rxjs"
import type { Prestamo, PrestamoRequest, DevolucionRequest } from "../models/prestamo.model"

@Injectable({
  providedIn: "root",
})
export class PrestamoService {
  private apiUrl = "http://localhost:8080/api/prestamos"

  constructor(private http: HttpClient) {}

  obtenerTodosLosPrestamos(): Observable<Prestamo[]> {
    return this.http.get<Prestamo[]>(this.apiUrl)
  }

  obtenerPrestamoPorId(id: number): Observable<Prestamo> {
    return this.http.get<Prestamo>(`${this.apiUrl}/${id}`)
  }

  obtenerPrestamosPorEstudiante(estudianteId: number): Observable<Prestamo[]> {
    return this.http.get<Prestamo[]>(`${this.apiUrl}/estudiante/${estudianteId}`)
  }

  obtenerPrestamosActivos(): Observable<Prestamo[]> {
    return this.http.get<Prestamo[]>(`${this.apiUrl}/activos`)
  }

  obtenerPrestamosVencidos(): Observable<Prestamo[]> {
    return this.http.get<Prestamo[]>(`${this.apiUrl}/vencidos`)
  }

  crearPrestamo(request: PrestamoRequest): Observable<Prestamo> {
    return this.http.post<Prestamo>(this.apiUrl, request)
  }

  devolverLibro(request: DevolucionRequest): Observable<Prestamo> {
    return this.http.post<Prestamo>(`${this.apiUrl}/devolver`, request)
  }

  marcarComoVencido(id: number): Observable<void> {
    return this.http.put<void>(`${this.apiUrl}/${id}/marcar-vencido`, null)
  }
}
