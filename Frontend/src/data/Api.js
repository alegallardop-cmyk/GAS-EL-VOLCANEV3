import axios from 'axios'
import img5kg from '../assets/img/galonde5.png'
import img11kg from '../assets/img/galonde11.png'
import img15kg from '../assets/img/galonde15.png'
import imgGenerica from '../assets/img/cilindro-generico.svg'

const api = axios.create({
  baseURL: 'http://localhost:8080/api',
})

api.interceptors.request.use((config) => {
  const token = localStorage.getItem('token')
  if (token) {
    config.headers.Authorization = 'Bearer ' + token
  }
  return config
})

function imagenSegunKilos(kilos) {
  if (kilos === 5) return img5kg
  if (kilos === 11) return img11kg
  if (kilos === 15) return img15kg
  return imgGenerica
}

export function convertirProducto(producto) {
  return {
    id: producto.id,
    imagen: imagenSegunKilos(producto.kilos),
    titulo: producto.nombre,
    descripcion: producto.descripcion,
    detalle: producto.descripcion,
    precio: producto.precio,
    kilos: producto.kilos,
    peso: producto.kilos + ' kg de gas licuado',
    uso: producto.uso,
    categoria: producto.categoria,
  }
}

function productoParaApi(datos) {
  return {
    nombre: datos.titulo,
    descripcion: datos.descripcion,
    kilos: Number(datos.kilos),
    precio: Number(datos.precio),
    categoria: datos.categoria,
    uso: datos.uso,
  }
}

function listaDesdeHateoas(datos) {
  return datos._embedded ? Object.values(datos._embedded)[0] : []
}

export async function obtenerProductos() {
  const respuesta = await api.get('/productos')
  return listaDesdeHateoas(respuesta.data).map(convertirProducto)
}

export async function crearProducto(datos) {
  const respuesta = await api.post('/productos', productoParaApi(datos))
  return convertirProducto(respuesta.data)
}

export async function actualizarProducto(id, datos) {
  const respuesta = await api.put('/productos/' + id, productoParaApi(datos))
  return convertirProducto(respuesta.data)
}

export async function eliminarProducto(id) {
  await api.delete('/productos/' + id)
}

export async function obtenerClientes() {
  const respuesta = await api.get('/clientes')
  return listaDesdeHateoas(respuesta.data)
}

export async function obtenerVentas() {
  const respuesta = await api.get('/ventas')
  return listaDesdeHateoas(respuesta.data)
}

export async function crearVenta(venta) {
  const respuesta = await api.post('/ventas', venta)
  return respuesta.data
}

export async function iniciarSesionApi(correo, clave) {
  try {
    const respuesta = await api.post('/auth/login', { correo, clave })
    return respuesta.data
  } catch (error) {
    if (error.response) return null
    throw error
  }
}

export async function registrarCliente(cliente) {
  try {
    await api.post('/auth/registro', cliente)
    return 'ok'
  } catch (error) {
    if (error.response && error.response.status === 409) return 'existe'
    if (error.response) return 'error'
    throw error
  }
}

export function mensajeDeError(error) {
  if (!error.response) return 'No se pudo conectar con el servidor'
  if (error.response.status === 401) return 'Tu sesión expiró, vuelve a iniciar sesión'
  if (error.response.status === 403) return 'No tienes permisos para esta acción'
  return 'Ocurrió un error en el servidor'
}
