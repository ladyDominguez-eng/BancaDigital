/*
 * QUÉ HACE: Pantalla de la bitácora con filtros.
 * PATRÓN: Componente (Angular)
 * PARA QUÉ SIRVE: agrupar lógica (.ts) y vista (.html) de una pantalla.
 */
import { Component, OnInit, inject, signal } from '@angular/core'; // Angular core: Component = declara un componente; OnInit = código al abrir la pantalla; inject = inyección de dependencias; signal = valor que actualiza la pantalla al cambiar
import { DatePipe } from '@angular/common'; // Angular Common: DatePipe = formatea fechas
import { AuditoriaService, Bitacora } from '../../services/auditoria';

@Component({
  selector: 'app-auditoria',
  imports: [DatePipe],
  templateUrl: './auditoria.html'
})
export class Auditoria implements OnInit {

  private servicio = inject(AuditoriaService);

  registros = signal<Bitacora[]>([]);

  usuarioId = signal<number | undefined>(undefined);
  fechaDesde = signal('');
  fechaHasta = signal('');

  ngOnInit() {
    this.cargarAuditoria();
  }

  cargarAuditoria() {

    this.servicio.listar(
      this.usuarioId(),
      this.fechaDesde(),
      this.fechaHasta()
    ).subscribe({
      next: datos => {
        this.registros.set(datos);
      },
      error: error => {
        console.error('Error al cargar auditoría:', error);
      }
    });
  }

  limpiarFiltros() {

    this.usuarioId.set(undefined);
    this.fechaDesde.set('');
    this.fechaHasta.set('');

    this.cargarAuditoria();
  }
}