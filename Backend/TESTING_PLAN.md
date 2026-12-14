# Plan de Pruebas - Gas El Volcán

## Objetivo

Validar el correcto funcionamiento del backend de Gas El Volcán mediante pruebas unitarias utilizando JUnit, Mockito y generación de datos ficticios con DataFaker.

---

## Herramientas

- Java 17
- Spring Boot
- JUnit 5
- Mockito
- DataFaker
- Spring Test (`MockHttpServletRequest`, `MockFilterChain`)

---

# Casos de Prueba

# CP-01: Registrar Producto

## Método

Creación de objeto `Producto`

## Objetivo

Verificar que un producto pueda crearse correctamente con información válida.

## Resultado Esperado

* El objeto Producto debe existir.
* El nombre del producto no debe ser nulo.
* Los kilos deben corresponder al valor asignado.
* El precio debe ser mayor a 0.

---

# CP-02: Registrar Cliente

## Método

Creación de objeto `Cliente`

## Objetivo

Verificar que un cliente pueda crearse correctamente con información válida.

## Resultado Esperado

* El objeto Cliente debe existir.
* El nombre del cliente no debe ser nulo.
* El correo electrónico debe contener un formato válido.
* La comuna debe corresponder al valor asignado.

---

# CP-03: Registrar Venta

## Método

Creación de objeto `Venta`

## Objetivo

Verificar que una venta pueda crearse correctamente y que el total corresponda a la cantidad por el precio.

## Resultado Esperado

* El objeto Venta debe existir.
* El total debe ser igual a la cantidad multiplicada por el precio.
* La fecha debe corresponder al día actual.

---

# CP-04: Guardar Producto

## Método

`ProductoService.guardar()`

## Objetivo

Verificar que el servicio guarde un producto usando el repositorio.

## Resultado Esperado

* El producto guardado no debe ser nulo.
* El nombre debe corresponder al producto enviado.

---

# CP-05: Buscar Producto que no existe

## Método

`ProductoService.buscarPorId()`

## Objetivo

Verificar que el servicio retorne nulo cuando el producto no existe.

## Resultado Esperado

* El resultado debe ser nulo.

---

# CP-06: Actualizar Producto

## Método

`ProductoService.actualizar()`

## Objetivo

Verificar que el servicio actualice los datos de un producto existente.

## Resultado Esperado

* El precio debe corresponder al nuevo valor.
* La descripción debe corresponder al nuevo valor.

---

# CP-07: Eliminar Producto

## Método

`ProductoService.eliminar()`

## Objetivo

Verificar que el servicio elimine un producto usando el repositorio.

## Resultado Esperado

* Se debe llamar al método `deleteById` del repositorio con el ID indicado.

---

# CP-08: Generar y leer Token JWT

## Método

`JwtUtil.generarToken()` y `JwtUtil.obtenerCorreo()`

## Objetivo

Verificar que el token generado sea válido y contenga el correo del usuario.

## Resultado Esperado

* El token debe ser válido.
* El correo obtenido del token debe ser igual al correo usado para generarlo.

---

# CP-09: Rechazar Token inválido

## Método

`JwtUtil.validarToken()`

## Objetivo

Verificar que un token falso sea rechazado.

## Resultado Esperado

* El token debe ser considerado inválido.

---

## Casos de Prueba

| ID    | Caso de Prueba               | Objetivo                                                        | Resultado Esperado                                                  | Tipo     |
| ----- | ---------------------------- | --------------------------------------------------------------- | ------------------------------------------------------------------- | -------- |
| CP-01 | Registrar Producto           | Validar la creación de un producto con información válida.      | El producto existe y posee nombre, kilos y precio válidos.           | Unitaria |
| CP-02 | Registrar Cliente            | Validar la creación de un cliente con información válida.       | El cliente existe y posee nombre, correo y comuna válidos.           | Unitaria |
| CP-03 | Registrar Venta              | Validar la creación de una venta y el cálculo de su total.      | La venta existe y el total corresponde a cantidad por precio.        | Unitaria |
| CP-04 | Guardar Producto             | Validar que el servicio guarde un producto.                     | El producto guardado existe y mantiene su nombre.                    | Unitaria |
| CP-05 | Buscar Producto que no existe| Validar la búsqueda de un ID inexistente.                       | El servicio retorna nulo.                                            | Unitaria |
| CP-06 | Actualizar Producto          | Validar la actualización de un producto existente.              | El producto queda con el nuevo precio y la nueva descripción.        | Unitaria |
| CP-07 | Eliminar Producto            | Validar la eliminación de un producto.                          | Se llama a `deleteById` con el ID indicado.                          | Unitaria |
| CP-08 | Generar y leer Token JWT     | Validar la generación de un token JWT.                          | El token es válido y contiene el correo del usuario.                 | Unitaria |
| CP-09 | Rechazar Token inválido      | Validar que un token falso sea rechazado.                       | El token es considerado inválido.                                    | Unitaria |
| CP-10 | Token guarda el rol | Validar que el token JWT incluya el rol del usuario. | `obtenerRol` devuelve ADMIN. | Unitaria |
| CP-11 | Encriptar clave y asignar rol USER | Validar que `ClienteService.guardar` encripte la contraseña. | La clave queda encriptada y el rol es USER. | Unitaria |
| CP-12 | Cargar contexto de la aplicación | Validar que Spring, la seguridad, MySQL y Flyway arranquen juntos. | El contexto carga sin errores. | Integración |
| CP-13 | Obtener todas las ventas | Validar que `VentaService` liste las ventas. | Se obtienen 2 ventas. | Unitaria |
| CP-14 | Guardar venta ignorando el ID | Validar que MySQL genere el ID de la venta. | La venta se guarda con ID nulo. | Unitaria |
| CP-15 | Buscar venta que no existe | Validar la búsqueda de un ID inexistente. | El servicio retorna nulo. | Unitaria |
| CP-16 | Actualizar despacho de una venta | Validar la actualización de comuna y horario. | La venta queda con la nueva comuna y horario. | Unitaria |
| CP-17 | Actualizar venta que no existe | Validar que no se guarde nada si el ID no existe. | Retorna nulo y no llama a `save`. | Unitaria |
| CP-18 | Eliminar venta | Validar la eliminación de una venta. | Se llama a `deleteById`. | Unitaria |
| CP-19 | Guardar cliente con rol ADMIN | Validar que se respete un rol enviado. | El rol se mantiene en ADMIN. | Unitaria |
| CP-20 | Buscar cliente por correo | Validar la búsqueda usada en el login. | Se encuentra el cliente. | Unitaria |
| CP-21 | Buscar correo que no existe | Validar la búsqueda de un correo inexistente. | El servicio retorna nulo. | Unitaria |
| CP-22 | Actualizar cliente sin clave | Validar que no se pierda la contraseña anterior. | La clave no cambia y no se encripta nada. | Unitaria |
| CP-23 | Actualizar cliente con clave nueva | Validar que la nueva contraseña se encripte. | La clave queda encriptada. | Unitaria |
| CP-24 | Actualizar cliente que no existe | Validar la actualización de un ID inexistente. | El servicio retorna nulo. | Unitaria |
| CP-25 | Eliminar cliente | Validar la eliminación de un cliente. | Se llama a `deleteById`. | Unitaria |
| CP-26 | Login correcto | Validar que el login entregue un token. | Responde 200 con un token de rol ADMIN. | Unitaria |
| CP-27 | Login con clave incorrecta | Validar el rechazo de credenciales inválidas. | Responde 401. | Unitaria |
| CP-28 | Login con correo inexistente | Validar el rechazo de un usuario que no existe. | Responde 401. | Unitaria |
| CP-29 | Registro con correo repetido | Validar que no se dupliquen cuentas. | Responde 409 y no guarda. | Unitaria |
| CP-30 | Registro de cliente nuevo | Validar que toda cuenta nueva quede como USER. | Responde 201 con rol USER. | Unitaria |
| CP-31 | Crear producto (controlador) | Validar la respuesta del POST. | Responde 201 con el producto. | Unitaria |
| CP-32 | Buscar producto inexistente (controlador) | Validar la respuesta para un ID que no existe. | Responde 404. | Unitaria |
| CP-33 | Actualizar producto (controlador) | Validar la respuesta del PUT. | Responde 200. | Unitaria |
| CP-34 | Actualizar producto inexistente (controlador) | Validar el PUT con un ID que no existe. | Responde 404. | Unitaria |
| CP-35 | Eliminar producto (controlador) | Validar la respuesta del DELETE. | Responde 204 y llama a eliminar. | Unitaria |
| CP-36 | Eliminar producto inexistente (controlador) | Validar el DELETE con un ID que no existe. | Responde 404 y no elimina. | Unitaria |
| CP-37 | Filtro JWT con token válido | Validar que `JwtFiltro` autentique al usuario. | El usuario queda autenticado con ROLE_ADMIN. | Unitaria |
| CP-38 | Filtro JWT sin encabezado | Validar una petición sin token. | No hay usuario autenticado. | Unitaria |
| CP-39 | Filtro JWT con token alterado | Validar que un token modificado sea rechazado. | No hay usuario autenticado. | Unitaria |

## Cómo ejecutar

En IntelliJ: clic derecho en `src/test/java` → **Run 'All Tests'** (39 pruebas). Para la cobertura: **More Run/Debug → Run 'All Tests' with Coverage**. La prueba CP-12 necesita MySQL encendido.
