# Cambios del 04/12/2026

## 1. Código comentado
Se comentó el backend y el frontend para facilitar el estudio: cabecera por archivo
(qué hace, patrón y para qué sirve), uso de cada librería importada y pasos principales.
No cambia el comportamiento.

## 2. Errores corregidos

| Archivo | Problema | Efecto | Solución |
|---|---|---|---|
| `backend/.../controller/loginController.java` | El archivo no se llamaba igual que la clase `LoginController` | El backend no compilaba | Archivo renombrado a `LoginController.java` |
| `backend/.../controller/LoginController.java` | La clave de la respuesta estaba escrita `"suc cess"` | El frontend espera `success` | Se corrigió a `"success"` |
| `backend/.../patterns/exportacion/ExportadorCsv.java` | La marca BOM se había convertido en `?` | El CSV para Excel empezaba con `?` y fallaba una prueba | Se escribe como código `0xFEFF` |
| `frontend/src/app/**/*.spec.ts` | Pruebas de plantilla que no coincidían con las clases actuales | `ng test` no compilaba | Pruebas actualizadas |

## 3. Verificación (en PC local, con PostgreSQL local)
- Backend: `mvn clean test`, 72 pruebas sin fallos.
- Login de prueba contra el backend local: responde `"success": true`.
- Frontend: `npm run build` correcto (queda una advertencia de tamaño en `login.css`).
- Frontend: `ng test`, 10 pruebas sin fallos.

No se verificó el despliegue en Render ni la conexión a Supabase.
