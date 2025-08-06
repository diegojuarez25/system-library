import { Injectable } from "@angular/core"
import { type HttpClient, HttpParams } from "@angular/common/http"
import type { Observable } from "rxjs"
import type { Libro } from "../models/libro.model"

@Injectable({
  providedIn: "root",
})
export class LibroService {
  private apiUrl = "http://localhost:8080/api/libros"

  constructor(private http: HttpClient) {}

  obtenerTodosLosLibros(): Observable<Libro[]> {
    return this.http.get<Libro[]>(this.apiUrl)
  }

  obtenerLibroPorId(id: number): Observable<Libro> {
    return this.http.get<Libro>(`${this.apiUrl}/${id}`)
  }

  buscarPorTitulo(titulo: string): Observable<Libro[]> {
    const params = new HttpParams().set("titulo", titulo)
    return this.http.get<Libro[]>(`${this.apiUrl}/buscar/titulo`, { params })
  }

  buscarPorAutor(autor: string): Observable<Libro[]> {
    const params = new HttpParams().set("autor", autor)
    return this.http.get<Libro[]>(`${this.apiUrl}/buscar/autor`, { params })
  }

  buscarPorCategoria(categoria: string): Observable<Libro[]> {
    const params = new HttpParams().set("categoria", categoria)
    return this.http.get<Libro[]>(`${this.apiUrl}/buscar/categoria`, { params })
  }

  crearLibro(libro: Libro): Observable<Libro> {
    return this.http.post<Libro>(this.apiUrl, libro)
  }

  actualizarLibro(id: number, libro: Libro): Observable<Libro> {
    return this.http.put<Libro>(`${this.apiUrl}/${id}`, libro)
  }

  eliminarLibro(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`)
  }

  actualizarInventario(id: number, cantidadTotal: number, ubicacion: string): Observable<void> {
    const params = new HttpParams().set("cantidadTotal", cantidadTotal.toString()).set("ubicacion", ubicacion)
    return this.http.put<void>(`${this.apiUrl}/${id}/inventario`, null, { params })
  }
}
