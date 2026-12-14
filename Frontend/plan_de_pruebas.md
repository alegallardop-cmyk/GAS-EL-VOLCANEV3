# Plan de Pruebas Unitarias

**Nombre de los Estudiantes:** Alen Gallardo y Benjamín Leiva
<br />

**Componente / Módulo Principal:** Validaciones, Api.js (integración con el backend), formularios de login, registro, despacho y producto, catálogo, menú por rol, RutaPrivada, carrito, perfil y Panel de control.
<br />

**Fecha:** 14-12-2026

| ID | Componente<br>*(describe)* | Caso de Prueba<br>*(it / test)* | Preparación<br>*(Arrange: props, mocks)* | Acción<br>*(Act: fireEvent, render)* | Resultado Esperado<br>*(Assert: expect)* | Estado<br>*(Pasa / Falla)* |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| 1 | Validaciones de formularios | Login: rechaza un correo sin formato válido | Objeto `datos` con correo `correo-sin-arroba` y clave `clave1234` | Se llama a `validarLogin(datos)` | `errores.correo` es "El correo no tiene un formato válido" | Pasa |
| 2 | Validaciones de formularios | Login: rechaza una contraseña de menos de 8 caracteres | Objeto `datos` con correo `admin@volcan.cl` y clave `123` | Se llama a `validarLogin(datos)` | `errores.clave` es "La contraseña debe tener al menos 8 caracteres" | Pasa |
| 3 | Validaciones de formularios | Registro: rechaza a un menor de 18 años y contraseñas distintas | Objeto `datos` con fecha de nacimiento `2015-01-01` y contraseñas distintas | Se llama a `validarRegistro(datos)` | `errores.fecnac` es "Debes ser mayor de 18 años para registrarte" y `errores.confirmarClave` es "Las contraseñas no coinciden" | Pasa |
| 4 | Validaciones de formularios | Panel de control: rechaza un producto con precio 0 | Objeto `datos` del producto con precio `0` | Se llama a `validarProducto(datos)` | `errores.precio` es "El precio debe ser mayor a 0" | Pasa |
| 5 | Componentes del catálogo | TarjetaProducto muestra el nombre y el precio con formato | Props del cilindro de 11 kg (`productoMock`) dentro de `MemoryRouter` | `render(<TarjetaProducto {...productoMock} />)` | Se muestra "Cilindro de gas 11 kg" y "$16.990" (`toBeInTheDocument`) | Pasa |
| 6 | Componentes del catálogo | BotonFavorito cambia a "★ Favorito" al hacer click | Sin props | `render(<BotonFavorito />)` y `fireEvent.click(boton)` | El botón tiene el texto "★ Favorito" (`toHaveTextContent`) | Pasa |
| 7 | Componentes del catálogo | El filtro "Comercial" muestra solo el cilindro de 15 kg | Prop `productos` con los 3 cilindros, dentro de `MemoryRouter` | `render(<Productos />)` y `fireEvent.click` en "Comercial" | Hay 1 solo título y es "Cilindro de gas 15 kg" | Pasa |
| 8 | Componentes del catálogo | DetalleProducto calcula el total según la cantidad | Prop `producto` (11 kg) y `agregarAlCarrito` vacío | `fireEvent.change` cantidad a 3 y `fireEvent.click` en "Calcular total" | Se muestra "Total: $50.970" | Pasa |
| 9 | Sesión y rutas privadas | Login muestra un error si las credenciales no existen | Prop `iniciarSesion` vacía; `localStorage` limpio; `iniciarSesionApi` simulada con `vi.mock` respondiendo `null` (como el 401 del backend) | Se escriben `nadie@volcan.cl` / `clave12345` y `fireEvent.click` en "Iniciar sesión" | Se muestra "Correo o contraseña incorrectos" (`findByText`) | Pasa |
| 10 | Sesión y rutas privadas | RutaPrivada redirige al login si no hay sesión en localStorage | `localStorage` sin usuario; `MemoryRouter` con ruta inicial `/admin` | `render` de las rutas `/admin` (protegida) y `/login` | Se muestra "Pantalla de login" y no se muestra "Panel de control" | Pasa |
| 11 | Sesión y rutas privadas | RutaPrivada no deja entrar al Panel a un usuario con rol USER | `localStorage` con token y usuario `{ rol: 'USER' }`; `MemoryRouter` con ruta inicial `/admin` | `render` de `/admin` protegida con `rol="ADMIN"` y de `/` | Se muestra "Página de inicio" y no se muestra "Panel de control" | Pasa |
| 12 | Integración con la API (Api.js) | El interceptor agrega el token JWT en el encabezado Authorization | axios simulado con `vi.mock`; `localStorage` con `token` | Se ejecuta el interceptor con `{ headers: {} }` | `Authorization` es `Bearer abc123` | Pasa |
| 13 | Integración con la API (Api.js) | El interceptor no agrega Authorization si no hay sesión | `localStorage` vacío | Se ejecuta el interceptor | `Authorization` no existe | Pasa |
| 14 | Integración con la API (Api.js) | obtenerProductos lee la lista HATEOAS y la adapta al frontend | GET simulado con `_embedded.productoList` | Se llama a `obtenerProductos()` | Se llamó a `/productos` y el título y peso quedan adaptados | Pasa |
| 15 | Integración con la API (Api.js) | obtenerVentas devuelve una lista vacía si la respuesta no trae _embedded | GET simulado con `{}` | Se llama a `obtenerVentas()` | Retorna `[]` | Pasa |
| 16 | Integración con la API (Api.js) | crearProducto envía los datos con el formato del backend | POST simulado | Se llama a `crearProducto` con kilos y precio como texto | Se envía `nombre`, y kilos y precio como números | Pasa |
| 17 | Integración con la API (Api.js) | actualizarProducto, eliminarProducto y crearVenta usan PUT, DELETE y POST | PUT, DELETE y POST simulados | Se llaman las tres funciones | Se usan `/productos/7` y se retorna la venta | Pasa |
| 18 | Integración con la API (Api.js) | iniciarSesionApi devuelve null con credenciales incorrectas (401) | POST rechazado con status 401 | Se llama a `iniciarSesionApi` | Retorna `null` | Pasa |
| 19 | Integración con la API (Api.js) | registrarCliente distingue cuenta creada, correo repetido (409) y error | POST: éxito, 409 y 500 | Se llama 3 veces a `registrarCliente` | Retorna `ok`, `existe` y `error` | Pasa |
| 20 | Integración con la API (Api.js) | mensajeDeError traduce los errores HTTP a mensajes para el usuario | Errores sin respuesta, 401, 403 y 500 | Se llama a `mensajeDeError` | Se obtiene el mensaje correcto para cada caso | Pasa |
| 21 | Formularios con validación | Registro enviado vacío muestra los errores y no llama a la API | `registrarCliente` simulado | `fireEvent.click` en "Crear cuenta" | Se muestran los errores y no se llama a la API | Pasa |
| 22 | Formularios con validación | Registro con datos válidos crea la cuenta | `registrarCliente` responde `ok` | Se completan los campos y se envía | Se muestra "Cuenta creada correctamente, Ana" | Pasa |
| 23 | Formularios con validación | Registro con un correo ya registrado muestra el aviso | `registrarCliente` responde `existe` | Se completan los campos y se envía | Se muestra "Ya existe una cuenta con ese correo" | Pasa |
| 24 | Formularios con validación | Despacho enviado vacío muestra errores y no confirma el pedido | `confirmarPedido` simulado | `fireEvent.click` en "Confirmar pedido" | Se muestran los errores y no se confirma | Pasa |
| 25 | Formularios con validación | Despacho con datos válidos confirma el pedido | `confirmarPedido` simulado | Se completan los campos y se envía | `confirmarPedido` recibe la comuna y el medio de pago | Pasa |
| 26 | Formularios con validación | Producto con nombre corto y descripción vacía no se guarda | `guardarProducto` simulado | Nombre "Ci" y clic en "Agregar producto" | Se muestran los errores y no se guarda | Pasa |
| 27 | Formularios con validación | Producto válido se envía y muestra error si el servidor falla | `guardarProducto` rechaza la promesa | Se completan los campos y se envía | Se muestra "No se pudo conectar con el servidor" | Pasa |
| 28 | Navegación y pantallas según el rol | Sin sesión el menú muestra Iniciar sesión y Registrarse, pero no el Panel | `usuario` nulo, `MemoryRouter` | `render(<MenuNavegacion />)` | No aparece "Panel de control" | Pasa |
| 29 | Navegación y pantallas según el rol | Un cliente (USER) ve Mi perfil y Cerrar sesión, pero no el Panel | `usuario` con rol USER | `render(<MenuNavegacion />)` | Aparece "Mi perfil" y no "Panel de control" | Pasa |
| 30 | Navegación y pantallas según el rol | La administradora (ADMIN) ve el Panel de control | `usuario` con rol ADMIN | `render(<MenuNavegacion />)` | Aparece "Panel de control" | Pasa |
| 31 | Navegación y pantallas según el rol | La tabla de productos llama a editar y eliminar con el producto elegido | `editar` y `eliminar` simulados | `fireEvent.click` en Editar y Eliminar | Se llaman con el producto de esa fila | Pasa |
| 32 | Navegación y pantallas según el rol | El carrito pide iniciar sesión antes de confirmar el pedido | Carrito con 2 cilindros y `usuario` nulo | `render(<Carrito />)` | Total $19.980 y enlace a iniciar sesión, sin botón de confirmar | Pasa |
| 33 | Navegación y pantallas según el rol | Mi perfil muestra los datos y el rol del usuario | `usuario` con rol USER | `render(<Perfil />)` | Se muestra el correo y "Cliente" | Pasa |
| 34 | Panel de control y páginas principales | El Panel carga las ventas y los clientes desde la API | `obtenerClientes` y `obtenerVentas` simulados | `render(<Admin />)` | Se muestran el correo del cliente y el medio de pago | Pasa |
| 35 | Panel de control y páginas principales | El Panel muestra un mensaje si la API rechaza la carga (403) | `obtenerClientes` rechaza con 403 | `render(<Admin />)` | Se muestra "No tienes permisos para esta acción" | Pasa |
| 36 | Panel de control y páginas principales | Eliminar un producto pide confirmación y muestra "Producto eliminado" | `window.confirm` devuelve true | `fireEvent.click` en Eliminar | Se llama a `borrarProducto` y aparece el mensaje | Pasa |
| 37 | Panel de control y páginas principales | Editar carga el producto en el formulario y guarda los cambios | `editarProducto` simulado | Clic en Editar, cambio de precio y "Guardar cambios" | Se muestra "Producto actualizado" | Pasa |
| 38 | Panel de control y páginas principales | El encabezado y la página de inicio se muestran correctamente | Sin sesión, `MemoryRouter` | `render(<Header /> <Home />)` | Aparecen "Gas El Volcán" y "¿Por qué elegirnos?" | Pasa |
| 39 | Panel de control y páginas principales | Un producto que no existe muestra la página 404 | Ruta inicial `/producto/99` | `render` de la ruta de producto | Se muestra "Error 404 - Página no encontrada" | Pasa |
