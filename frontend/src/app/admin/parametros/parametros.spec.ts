// CORRECCIÓN: prueba actualizada; la anterior era la plantilla inicial y no coincidía con el código actual.
import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http'; // cliente HTTP que usan los servicios
import { provideHttpClientTesting } from '@angular/common/http/testing'; // evita llamadas reales al backend
import { provideRouter } from '@angular/router'; // enrutador vacío para la prueba
import { Parametros } from './parametros';

describe('Parametros', () => {
  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting(), provideRouter([])],
    });
  });

  it('se puede crear', () => {
    expect(TestBed.createComponent(Parametros).componentInstance).toBeTruthy();
  });
});
