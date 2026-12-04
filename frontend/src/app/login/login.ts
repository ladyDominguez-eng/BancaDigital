/*
 * QUÉ HACE: Lógica del inicio de sesión: valida el formulario, llama a AuthService y redirige según el rol.
 * PATRÓN: Componente (Angular)
 * PARA QUÉ SIRVE: agrupar lógica (.ts) y vista (.html) de una pantalla.
 */
import { Component, inject, signal } from '@angular/core'; // Angular core: Component = declara un componente; inject = inyección de dependencias; signal = valor que actualiza la pantalla al cambiar
import { Router } from '@angular/router'; // Angular Router: Router = navega entre pantallas
import { FormsModule } from '@angular/forms'; // Angular Forms: FormsModule = formularios y [(ngModel)]
import { AuthService } from '../services/auth';

@Component({
  selector: 'app-login',
  imports: [FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.css'
})
export class Login {
  private router = inject(Router);
  private auth = inject(AuthService);

  roles = [
    { valor: 'ADMIN',   texto: 'Administrador' },
    { valor: 'CLIENTE', texto: 'Cliente' },
    { valor: 'ASESOR',  texto: 'Asesor de Crédito' },
    { valor: 'CAJERO',  texto: 'Cajero' },
    { valor: 'AUDITOR', texto: 'Auditor' },
  ];

  // Pantalla inicial de cada rol
  private rutas: Record<string, string> = {
    ADMIN: '/admin', CLIENTE: '/cliente', ASESOR: '/asesor', CAJERO: '/cajero', AUDITOR: '/auditor',
  };

  rol = '';
  username = '';
  password = '';
  // signal: la app no usa zone.js, y el mensaje se asigna dentro de una respuesta HTTP;
  // sin signal el aviso de error nunca aparecía en pantalla.
  mensaje = signal('');

  // Se ejecuta al enviar el formulario: valida, llama a la API y redirige según el rol
  ingresar() {
    if (!this.rol || !this.username || !this.password) {
      this.mensaje.set('Completa todos los campos.');
      return;
    }
    // subscribe: la petición recién se envía aquí; next = éxito, error = fallo
    this.auth.iniciarSesion(this.username, this.password, this.rol).subscribe({
      next: respuesta => this.router.navigate([this.rutas[respuesta.rol] ?? '/login']),
      error: e => this.mensaje.set(e.error?.error ?? 'No se pudo conectar con el servidor.')
    });
  }
}
