/*
 * QUÉ HACE: Peticiones para listar y actualizar parámetros.
 * PATRÓN: Servicio + Inyección de dependencias
 * PARA QUÉ SIRVE: concentrar las llamadas HTTP y reutilizarlas desde los componentes.
 */
import { Injectable, inject } from '@angular/core'; // Angular core: Injectable = declara un servicio; inject = inyección de dependencias
import { HttpClient } from '@angular/common/http'; // Angular HTTP: HttpClient = hace peticiones HTTP
import { Observable } from 'rxjs'; // RxJS: Observable = respuesta que llega después
import { API_URL } from '../config';

export interface Parametro {
  id: number;
  nombre: string;
  valor: string;
  descripcion: string;
}

@Injectable({ providedIn: 'root' })
export class ParametroService {
  private http = inject(HttpClient);
  private url = `${API_URL}/parametros`;

  listar(): Observable<Parametro[]> {
    return this.http.get<Parametro[]>(this.url);
  }

  actualizar(id: number, valor: string): Observable<any> {
    return this.http.put(`${this.url}/${id}`, { valor });
  }
}