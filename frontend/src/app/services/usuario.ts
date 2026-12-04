/*
 * QUÉ HACE: Peticiones de gestión de usuarios y registro de clientes.
 * PATRÓN: Servicio + Inyección de dependencias
 * PARA QUÉ SIRVE: concentrar las llamadas HTTP y reutilizarlas desde los componentes.
 */
import { Injectable, inject } from '@angular/core'; // Angular core: Injectable = declara un servicio; inject = inyección de dependencias
import { HttpClient } from '@angular/common/http'; // Angular HTTP: HttpClient = hace peticiones HTTP
import { Observable } from 'rxjs'; // RxJS: Observable = respuesta que llega después
import { API_URL } from '../config';

export interface Usuario {
  id: number;
  username: string;
  rol: string;
  activo: boolean;
}

/** Datos para dar de alta a un cliente con su primera cuenta. */
export interface NuevoCliente {
  username: string;
  password: string;
  dni: string;
  nombres: string;
  apellidos: string;
  tipoCuenta: string;
  saldoInicial: number | null;
}

export interface ClienteRegistrado {
  usuarioId: number;
  clienteId: number;
  cuentaId: number;
  numeroCuenta: string;
  comprobante: string | null;
}

@Injectable({ providedIn: 'root' })
export class UsuarioService {

  private http = inject(HttpClient);
private url = `${API_URL}/usuarios`;

  // GET: lista los usuarios
  listar(): Observable<Usuario[]> {
    return this.http.get<Usuario[]>(this.url);
  }

  // POST: crea un usuario del personal
  crear(username: string, password: string, rol: string): Observable<Usuario> {
    return this.http.post<Usuario>(this.url, { username, password, rol });
  }

  // POST: registra cliente y cuenta
  registrarCliente(datos: NuevoCliente): Observable<ClienteRegistrado> {
    return this.http.post<ClienteRegistrado>(`${this.url}/clientes`, datos);
  }

  // PUT: cambia el rol
  cambiarRol(id: number, rol: string): Observable<any> {
    return this.http.put(`${this.url}/${id}/rol`, { rol });
  }

  // PUT: activa o desactiva
  cambiarEstado(id: number, activo: boolean): Observable<any> {
    return this.http.put(`${this.url}/${id}/estado`, { activo });
  }

}