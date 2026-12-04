/*
 * QUÉ HACE: Peticiones de la bitácora de accesos.
 * PATRÓN: Servicio + Inyección de dependencias
 * PARA QUÉ SIRVE: concentrar las llamadas HTTP y reutilizarlas desde los componentes.
 */
import { Injectable, inject } from '@angular/core'; // Angular core: Injectable = declara un servicio; inject = inyección de dependencias
import { HttpClient } from '@angular/common/http'; // Angular HTTP: HttpClient = hace peticiones HTTP
import { Observable } from 'rxjs'; // RxJS: Observable = respuesta que llega después
import { API_URL } from '../config';

export interface Bitacora {
  id: number;
  usuarioId: number;
  username: string;
  rol: string;
  accion: string;
  fecha: string;
}

@Injectable({
  providedIn: 'root'
})
export class AuditoriaService {

  private http = inject(HttpClient);

  private url = `${API_URL}/auditoria`;

  listar(
    usuarioId?: number,
    fechaDesde?: string,
    fechaHasta?: string
  ): Observable<Bitacora[]> {

    const params: any = {};

    if (usuarioId) {
      params.usuarioId = usuarioId;
    }

    if (fechaDesde) {
      params.fechaDesde = fechaDesde;
    }

    if (fechaHasta) {
      params.fechaHasta = fechaHasta;
    }

    return this.http.get<Bitacora[]>(this.url, { params });
  }
}