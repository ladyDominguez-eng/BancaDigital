/*
 * QUÉ HACE: Componente raíz: solo muestra la pantalla que indique el enrutador.
 * PATRÓN: Componente (Angular)
 * PARA QUÉ SIRVE: agrupar lógica (.ts) y vista (.html) de una pantalla.
 */
import { Component } from '@angular/core'; // Angular core: Component = declara un componente
import { RouterOutlet } from '@angular/router'; // Angular Router: RouterOutlet = lugar donde se pinta la ruta

@Component({
  selector: 'app-root',
  imports: [RouterOutlet],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {}
