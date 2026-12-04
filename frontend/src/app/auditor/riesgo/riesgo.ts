/*
 * QUÉ HACE: Reporte de operaciones sospechosas.
 * PATRÓN: Componente (Angular)
 * PARA QUÉ SIRVE: agrupar lógica (.ts) y vista (.html) de una pantalla.
 */
import { Component, OnInit, inject, signal } from '@angular/core'; // Angular core: Component = declara un componente; OnInit = código al abrir la pantalla; inject = inyección de dependencias; signal = valor que actualiza la pantalla al cambiar
import { DatePipe, DecimalPipe } from '@angular/common'; // Angular Common: DatePipe = formatea fechas; DecimalPipe = formatea números y montos
import { FormsModule } from '@angular/forms'; // Angular Forms: FormsModule = formularios y [(ngModel)]
import { AlertaRiesgo, AuditorService } from '../../services/auditor';

/** Reporte de riesgo: operaciones que las reglas del backend marcan como sospechosas. */
@Component({
  selector: 'app-riesgo',
  imports: [FormsModule, DecimalPipe, DatePipe],
  templateUrl: './riesgo.html'
})
export class Riesgo implements OnInit {
  private servicio = inject(AuditorService);

  desde = '';
  hasta = '';
  alertas = signal<AlertaRiesgo[]>([]);
  mensaje = signal('');
  consultado = signal(false);

  ngOnInit() { this.generar(); }

  generar() {
    this.servicio.riesgo(this.desde, this.hasta).subscribe({
      next: lista => {
        this.alertas.set(lista);
        this.consultado.set(true);
        this.mensaje.set('');
      },
      error: e => {
        this.alertas.set([]);
        this.mensaje.set(e.error?.error ?? 'No se pudo generar el reporte.');
      }
    });
  }

  // Nombre legible de la regla que generó la alerta
  nombreRegla(regla: string): string {
    return regla === 'MONTO_ALTO' ? 'Monto alto'
         : regla === 'OPERACIONES_FRECUENTES' ? 'Operaciones frecuentes'
         : regla;
  }
}
