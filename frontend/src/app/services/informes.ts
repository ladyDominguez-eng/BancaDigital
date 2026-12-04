/*
 * QUÉ HACE: Peticiones de los informes.
 * PATRÓN: Servicio + Inyección de dependencias
 * PARA QUÉ SIRVE: concentrar las llamadas HTTP y reutilizarlas desde los componentes.
 */
import { Injectable, inject } from '@angular/core'; // Angular core: Injectable = declara un servicio; inject = inyección de dependencias
import { HttpClient } from '@angular/common/http'; // Angular HTTP: HttpClient = hace peticiones HTTP
import { Observable } from 'rxjs'; // RxJS: Observable = respuesta que llega después
import { API_URL } from '../config';

@Injectable({
  providedIn: 'root'
})
export class InformesService {

  private http = inject(HttpClient);


private url = `${API_URL}/informes`;

  usuariosPorRol(): Observable<any[]> {
    return this.http.get<any[]>(`${this.url}/usuarios`);
  }

  resumenCuentas(): Observable<any> {
    return this.http.get<any>(`${this.url}/cuentas`);
  }

  transaccionesPorTipo(): Observable<any[]> {
    return this.http.get<any[]>(`${this.url}/transacciones`);
  }
}