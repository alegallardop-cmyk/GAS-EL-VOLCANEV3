# Gas El Volcán – React

## Cómo ejecutar
1. Levantar el backend (proyecto Spring Boot `Gas-el-volcan`) en `http://localhost:8080`.
2. Levantar este proyecto:
```bash
npm install
npm run dev
npx vitest run
```

## Conexión con el backend
Las llamadas a la API están en `src/data/Api.js` y usan **Axios** (`http://localhost:8080/api`):

| Página | Endpoint |
|---|---|
| Productos / Detalle | `GET /api/productos` |
| Iniciar sesión | `POST /api/auth/login` (guarda el token JWT y el usuario en localStorage) |
| Panel de control | `POST`, `PUT`, `DELETE /api/productos` · `GET /api/clientes` · `GET /api/ventas` |
| Carrito (confirmar pedido) | `POST /api/ventas` |
| Registro | `POST /api/auth/registro` |

El token se agrega automáticamente a cada petición con un **interceptor** de Axios.

## Usuarios de prueba
| Correo | Contraseña | Rol |
|---|---|---|
| admin@volcan.cl | admin2026 | ADMIN |
| juan.perez@gmail.com | cliente2026 | USER |

## Rutas
| Ruta | Página |
|---|---|
| `/` | Inicio |
| `/productos` | Productos |
| `/producto/:id` | Detalle de producto |
| `/login` | Login |
| `/registro` | Registro |
| `/carrito` | Carrito de compras (confirmar el pedido requiere sesión) |
| `/perfil` | Mi perfil (USER o ADMIN) |
| `/admin` | Panel de Control: CRUD de productos, ventas y clientes (solo ADMIN) |
| `*` | Error 404 |
