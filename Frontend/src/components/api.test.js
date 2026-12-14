const instancia = vi.hoisted(() => ({
  interceptors: { request: { use: vi.fn() } },
  get: vi.fn(),
  post: vi.fn(),
  put: vi.fn(),
  delete: vi.fn(),
}))

vi.mock('axios', () => ({ default: { create: () => instancia } }))

import {
  obtenerProductos,
  crearProducto,
  actualizarProducto,
  eliminarProducto,
  obtenerVentas,
  crearVenta,
  iniciarSesionApi,
  registrarCliente,
  mensajeDeError,
} from '../data/Api'

const interceptor = instancia.interceptors.request.use.mock.calls[0][0]

const productoApi = {
  id: 7,
  nombre: 'Cilindro de gas 45 kg',
  descripcion: 'Para uso industrial',
  kilos: 45,
  precio: 59990,
  categoria: 'Comercial',
  uso: 'Calderas',
}

describe('Integración con la API (Api.js)', () => {
  beforeEach(() => {
    localStorage.clear()
    vi.clearAllMocks()
  })

  it('12. El interceptor agrega el token JWT en el encabezado Authorization', () => {
    localStorage.setItem('token', 'abc123')

    const config = interceptor({ headers: {} })

    expect(config.headers.Authorization).toBe('Bearer abc123')
  })

  it('13. El interceptor no agrega Authorization si no hay sesión', () => {
    const config = interceptor({ headers: {} })

    expect(config.headers.Authorization).toBeUndefined()
  })

  it('14. obtenerProductos lee la lista HATEOAS y la adapta al frontend', async () => {
    instancia.get.mockResolvedValue({ data: { _embedded: { productoList: [productoApi] } } })

    const lista = await obtenerProductos()

    expect(instancia.get).toHaveBeenCalledWith('/productos')
    expect(lista[0].titulo).toBe('Cilindro de gas 45 kg')
    expect(lista[0].peso).toBe('45 kg de gas licuado')
  })

  it('15. obtenerVentas devuelve una lista vacía si la respuesta no trae _embedded', async () => {
    instancia.get.mockResolvedValue({ data: {} })

    const lista = await obtenerVentas()

    expect(lista).toEqual([])
  })

  it('16. crearProducto envía los datos con el formato del backend', async () => {
    instancia.post.mockResolvedValue({ data: productoApi })

    const nuevo = await crearProducto({
      titulo: 'Cilindro de gas 45 kg',
      descripcion: 'Para uso industrial',
      kilos: '45',
      precio: '59990',
      categoria: 'Comercial',
      uso: 'Calderas',
    })

    expect(instancia.post).toHaveBeenCalledWith('/productos', {
      nombre: 'Cilindro de gas 45 kg',
      descripcion: 'Para uso industrial',
      kilos: 45,
      precio: 59990,
      categoria: 'Comercial',
      uso: 'Calderas',
    })
    expect(nuevo.id).toBe(7)
  })

  it('17. actualizarProducto, eliminarProducto y crearVenta usan PUT, DELETE y POST', async () => {
    instancia.put.mockResolvedValue({ data: productoApi })
    instancia.delete.mockResolvedValue({})
    instancia.post.mockResolvedValue({ data: { id: 3 } })

    await actualizarProducto(7, { titulo: 'X', descripcion: 'Y', kilos: 1, precio: 1, categoria: 'Comercial', uso: '' })
    await eliminarProducto(7)
    const venta = await crearVenta({ productoId: 7, cantidad: 1 })

    expect(instancia.put).toHaveBeenCalledWith('/productos/7', expect.any(Object))
    expect(instancia.delete).toHaveBeenCalledWith('/productos/7')
    expect(venta.id).toBe(3)
  })

  it('18. iniciarSesionApi devuelve null con credenciales incorrectas (401)', async () => {
    instancia.post.mockRejectedValue({ response: { status: 401 } })

    const respuesta = await iniciarSesionApi('juan.perez@gmail.com', 'malaClave1')

    expect(respuesta).toBeNull()
  })

  it('19. registrarCliente distingue cuenta creada, correo repetido (409) y error', async () => {
    instancia.post.mockResolvedValueOnce({ data: {} })
    instancia.post.mockRejectedValueOnce({ response: { status: 409 } })
    instancia.post.mockRejectedValueOnce({ response: { status: 500 } })

    expect(await registrarCliente({})).toBe('ok')
    expect(await registrarCliente({})).toBe('existe')
    expect(await registrarCliente({})).toBe('error')
  })

  it('20. mensajeDeError traduce los errores HTTP a mensajes para el usuario', () => {
    expect(mensajeDeError({})).toBe('No se pudo conectar con el servidor')
    expect(mensajeDeError({ response: { status: 401 } })).toBe('Tu sesión expiró, vuelve a iniciar sesión')
    expect(mensajeDeError({ response: { status: 403 } })).toBe('No tienes permisos para esta acción')
    expect(mensajeDeError({ response: { status: 500 } })).toBe('Ocurrió un error en el servidor')
  })
})
