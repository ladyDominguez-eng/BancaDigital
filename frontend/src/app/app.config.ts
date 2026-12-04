/*
 * QUÉ HACE: Configura Angular: rutas, cliente HTTP y el interceptor que agrega el token.
 */
import { ApplicationConfig, provideBrowserGlobalErrorListeners } from '@angular/core'; // Angular core: ApplicationConfig = tipo de la configuración; provideBrowserGlobalErrorListeners = captura errores globales
import { provideRouter } from '@angular/router'; // Angular Router: provideRouter = activa las rutas
import { provideHttpClient, withInterceptors } from '@angular/common/http'; // Angular HTTP: provideHttpClient = activa HttpClient; withInterceptors = registra interceptores
import { routes } from './app.routes';
import { authInterceptor } from './auth.interceptor';

export const appConfig: ApplicationConfig = {
  providers: [
    provideBrowserGlobalErrorListeners(),
    provideRouter(routes),
    // HttpClient con el interceptor que añade el token
    provideHttpClient(withInterceptors([authInterceptor]))
  ]
};
