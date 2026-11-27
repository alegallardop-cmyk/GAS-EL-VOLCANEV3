# Gas El Volcán – Backend (Spring Boot)

Alen Gallardo y Benjamín Leiva

Ver **INSTRUCCIONES_EJECUCION.md** para levantar MySQL, el backend y el frontend.

## Tecnologías
Spring Boot · Spring Data JPA · MySQL · Flyway · Spring Security + JWT (jjwt) · BCrypt · Swagger (springdoc) · HATEOAS · JUnit + Mockito + DataFaker

## Estructura
```
src/main/java/cl/duoc/Gas_el_volcan/
├── config/       SecurityConfig (roles, CORS, BCrypt) y SwaggerConfig
├── controller/   AuthController, ProductoController, ClienteController, VentaController
├── dto/          LoginRequest, LoginResponse
├── model/        Producto, Cliente, Venta (entidades JPA)
├── repository/   Interfaces JpaRepository
├── security/     JwtUtil (crea y lee tokens) y JwtFiltro (valida el token en cada petición)
└── service/      Lógica CRUD de cada entidad
src/main/resources/db/migration/   Migraciones Flyway V1 a V5
database/gas_el_volcan.sql         Script completo para crear y poblar la base de datos
```

## Migraciones Flyway
| Versión | Descripción |
|---|---|
| V1 | Crea las tablas `producto`, `cliente` y `venta` |
| V2 | Inserta 3 productos, 2 clientes y 2 ventas |
| V3 | Agrega la columna `uso` a `producto` |
| V4 | Agrega `clave` (BCrypt) y `rol` a `cliente`, y crea el usuario ADMIN |
| V5 | Agrega dirección, comuna y horario de despacho a `venta` |

## Endpoints
| Método | Ruta | Acceso |
|---|---|---|
| POST | /api/auth/login | Público |
| POST | /api/auth/registro | Público (crea rol USER) |
| GET | /api/productos, /api/productos/{id} | Público (con HATEOAS) |
| POST, PUT, DELETE | /api/productos | ADMIN |
| GET, POST, PUT, DELETE | /api/clientes | ADMIN |
| POST | /api/ventas | USER o ADMIN |
| GET, PUT, DELETE | /api/ventas | ADMIN |

## Probar en Swagger
1. `POST /api/auth/login` con `{ "correo": "admin@volcan.cl", "clave": "admin2026" }`.
2. Copiar el `token`, presionar **Authorize** y pegarlo.
3. Probar los endpoints. Con un token de USER, `DELETE /api/productos/{id}` responde **403**.
