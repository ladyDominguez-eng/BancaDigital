/*
 * QUÉ HACE: Punto de arranque del frontend: levanta la aplicación Angular.
 */
import { bootstrapApplication } from '@angular/platform-browser'; // Angular navegador: bootstrapApplication = arranca la aplicación
import { appConfig } from './app/app.config';
import { App } from './app/app';

bootstrapApplication(App, appConfig).catch((err) => console.error(err));
