/*
 * QUÉ HACE: Consulta e impresión de comprobantes.
 * PATRÓN: Componente (Angular)
 * PARA QUÉ SIRVE: agrupar lógica (.ts) y vista (.html) de una pantalla.
 */
import { Component, inject, signal } from '@angular/core'; // Angular core: Component = declara un componente; inject = inyección de dependencias; signal = valor que actualiza la pantalla al cambiar
import { DatePipe, DecimalPipe } from '@angular/common'; // Angular Common: DatePipe = formatea fechas; DecimalPipe = formatea números y montos
import { FormsModule } from '@angular/forms'; // Angular Forms: FormsModule = formularios y [(ngModel)]
import { CajeroService } from '../../services/cajero';
import { Transaccion } from '../../services/cliente';

/** RF-14: el cajero consulta e imprime el comprobante de una operación. */
@Component({
  selector: 'app-comprobantes',
  imports: [FormsModule, DecimalPipe, DatePipe],
  templateUrl: './comprobantes.html'
})
export class Comprobantes {
  private servicio = inject(CajeroService);

  codigo = '';
  comprobante = signal<Transaccion | null>(null);
  mensaje = signal('');

  buscar() {
    this.comprobante.set(null);
    if (!this.codigo.trim()) {
      this.mensaje.set('Ingresa el código del comprobante.');
      return;
    }
    this.servicio.comprobante(this.codigo.trim()).subscribe({
      next: t => { this.comprobante.set(t); this.mensaje.set(''); },
      error: e => this.mensaje.set(e.error?.error ?? 'No se pudo consultar el comprobante.')
    });
  }

  imprimir() { window.print(); }
}
