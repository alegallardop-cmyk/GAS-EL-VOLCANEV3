# Gas El Volcán – Instrucciones de ejecución

Integrantes: **Alen Gallardo y Benjamín Leiva**

Aplicación Full Stack: **MySQL** (XAMPP) + **Spring Boot** (IntelliJ) + **React** (VS Code).

## Requisitos
- XAMPP (MySQL en el puerto 3306, usuario `root`, contraseña vacía)
- Java 17 o superior + IntelliJ IDEA
- Node.js + VS Code

## 1. Base de datos (MySQL)
1. Abrir el **XAMPP Control Panel** y presionar **Start** en **MySQL**.
2. **Opción A (recomendada):** no hacer nada más. Al iniciar el backend, la base `gas_el_volcan` se crea sola
   (`createDatabaseIfNotExist=true`) y **Flyway** ejecuta las migraciones `V1` a `V5`
   (tablas + datos de prueba).
3. **Opción B (script manual):** ejecutar `DataBase/gas_el_volcan.sql` en phpMyAdmin
   (`http://localhost/phpmyadmin` → pestaña SQL). Si se usa esta opción, poner
   `spring.flyway.enabled=false` en `application.properties` para que Flyway no vuelva a crear las tablas.

## 2. Backend (IntelliJ)
1. *File → Open* → carpeta **Backend**.
2. Ventana **Maven** → **Reload All Maven Projects**.
3. Revisar `src/main/resources/application.properties` (usuario y contraseña de MySQL).
4. Ejecutar `GasElVolcanApplication` (botón ▶). Debe aparecer `Tomcat started on port 8080`.
5. Swagger: `http://localhost:8080/swagger-ui.html`

## 3. Frontend (VS Code)
1. *Archivo → Abrir carpeta* → **Frontend**.
2. En la terminal:
```
npm install
npm run dev
```
3. Abrir `http://localhost:5173`

## 4. Usuarios de prueba
| Correo | Contraseña | Rol |
|---|---|---|
| admin@volcan.cl | admin2026 | ADMIN |
| juan.perez@gmail.com | cliente2026 | USER |
| maria.gonzalez@gmail.com | cliente2026 | USER |

También se pueden crear usuarios nuevos (rol USER) desde **Registrarse**.

## 5. Permisos por rol
| Recurso | Sin sesión | USER | ADMIN |
|---|---|---|---|
| Ver productos (`GET /api/productos`) | ✅ | ✅ | ✅ |
| Login y registro (`/api/auth/**`) | ✅ | ✅ | ✅ |
| Comprar (`POST /api/ventas`) | ❌ 401 | ✅ | ✅ |
| Crear, editar y eliminar productos | ❌ 401 | ❌ 403 | ✅ |
| Ver clientes y ventas, CRUD de clientes y ventas | ❌ 401 | ❌ 403 | ✅ |

## 6. Pruebas
- Backend: en IntelliJ, clic derecho en `src/test/java` → **Run 'All Tests'** (39 pruebas, JUnit + Mockito + DataFaker). Cobertura: **More Run/Debug → Run 'All Tests' with Coverage**.
  La prueba `contextLoads` necesita MySQL encendido.
- Frontend: `npx vitest run` (39 pruebas). Cobertura: `npm run coverage`.

## 7. Puertos
| Componente | Puerto |
|---|---|
| MySQL | 3306 |
| Backend | 8080 |
| Frontend | 5173 |
