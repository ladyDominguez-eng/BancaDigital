/*
 * QUÉ HACE: Peticiones del cliente: cuentas, movimientos, transferencias, pagos y créditos.
 * PATRÓN: Servicio + Inyección de dependencias
 * PARA QUÉ SIRVE: concentrar las llamadas HTTP y reutilizarlas desde los componentes.
 */
import { Injectable, inject } from '@angular/core'; // Angular core: Injectable = declara un servicio; inject = inyección de dependencias
import { HttpClient } from '@angular/common/http'; // Angular HTTP: HttpClient = hace peticiones HTTP
import { Observable } from 'rxjs'; // RxJS: Observable = respuesta que llega después
import { API_URL } from '../config';

export interface CuentaCliente {
  id: number;
  numero: string;
  tipo: string;
  saldo: number;
  saldoDisponible: number;
  estado: string;
}

/** Una operación con su comprobante (la devuelve el backend como TransaccionVista). */
export interface Transaccion {
  id: number;
  tipo: string;
  monto: number;
  fecha: string;
  cuentaOrigen: string | null;
  cuentaDestino: string | null;
  comprobante: string | null;
}

export interface Solicitud {
  id: number;
  clienteId: number;
  clienteNombre: string;
  clienteDni: string;
  asesorId: number | null;
  monto: number;
  plazoMeses: number;
  estado: string;
  observaciones: string | null;
  fecha: string;
  cuotaMensual: number;
}

export interface Servicio { codigo: string; nombre: string; }

@Injectable({ providedIn: 'root' })
export class ClienteService {
  private http = inject(HttpClient);
  private url = `${API_URL}/cliente`;

  // GET: cuentas del cliente conectado
  cuentas(): Observable<CuentaCliente[]> {
    return this.http.get<CuentaCliente[]>(`${this.url}/cuentas`);
  }

  movimientos(cuentaId: number): Observable<Transaccion[]> {
    return this.http.get<Transaccion[]>(`${this.url}/cuentas/${cuentaId}/movimientos`);
  }

  // POST: envía una transferencia
  transferir(cuentaOrigenId: number, numeroDestino: string, monto: number): Observable<Transaccion> {
    return this.http.post<Transaccion>(`${this.url}/transferencias`, { cuentaOrigenId, numeroDestino, monto });
  }

  servicios(): Observable<Servicio[]> {
    return this.http.get<Servicio[]>(`${this.url}/servicios`);
  }

  // POST: paga un servicio
  pagar(cuentaId: number, servicio: string, monto: number): Observable<Transaccion> {
    return this.http.post<Transaccion>(`${this.url}/pagos`, { cuentaId, servicio, monto });
  }

  creditos(): Observable<Solicitud[]> {
    return this.http.get<Solicitud[]>(`${this.url}/creditos`);
  }

  // POST: pide un crédito
  solicitarCredito(monto: number, plazoMeses: number): Observable<Solicitud> {
    return this.http.post<Solicitud>(`${this.url}/creditos`, { monto, plazoMeses });
  }
}
