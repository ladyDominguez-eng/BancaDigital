/*
 * QUÉ HACE: Búsqueda de cuentas por DNI o número.
 * PATRÓN: Componente (Angular)
 * PARA QUÉ SIRVE: agrupar lógica (.ts) y vista (.html) de una pantalla.
 */
import { Component, inject, signal } from '@angular/core'; // Angular core: Component = declara un componente; inject = inyección de dependencias; signal = valor que actualiza la pantalla al cambiar
import { FormsModule } from '@angular/forms'; // Angular Forms: FormsModule = formularios y [(ngModel)]
import { DecimalPipe } from '@angular/common'; // Angular Common: DecimalPipe = formatea números y montos
import { CajeroService, CuentaDto } from '../../services/cajero';

@Component({
  selector: 'app-cuentas',
  imports: [FormsModule, DecimalPipe],
  templateUrl: './cuentas.html'
})
export class Cuentas {
  private servicio = inject(CajeroService);

  dni = '';
  numero = '';
  cuentas = signal<CuentaDto[]>([]);
  mensaje = signal('');
  esError = signal(false);

  buscar() {
    this.servicio.consultar(this.dni.trim(), this.numero.trim()).subscribe({
      next: lista => {
        this.cuentas.set(lista);
        this.avisar(lista.length ? '' : 'No se encontraron cuentas.', lista.length === 0);
      },
      error: e => {
        this.cuentas.set([]);
        this.avisar(e.error?.error ?? 'No se pudo consultar.', true);
      }
    });
  }

  limpiar() {
    this.dni = '';
    this.numero = '';
    this.cuentas.set([]);
    this.avisar('', false);
  }

  private avisar(texto: string, error: boolean) {
    this.mensaje.set(texto);
    this.esError.set(error);
  }
}