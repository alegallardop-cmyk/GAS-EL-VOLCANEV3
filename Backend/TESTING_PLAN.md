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
