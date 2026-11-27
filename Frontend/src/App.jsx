import { useState, useEffect } from 'react'
import { Route, Routes, useNavigate } from 'react-router-dom'
import 'bootstrap/dist/css/bootstrap.min.css'
import './App.css'

import Header from './components/Header'
import Footer from './components/Footer'
import RutaPrivada from './components/RutaPrivada'

import Home from './views/Home'
import Productos from './views/Productos'
import Producto from './views/Producto'
import Login from './views/Login'
import Registro from './views/Registro'
import Admin from './views/Admin'
import Carrito from './views/Carrito'
import Perfil from './views/Perfil'
import NoEncontrado from './views/NoEncontrado'

import { productosIniciales } from './data/Productos'
import { obtenerProductos, crearProducto, actualizarProducto, eliminarProducto, crearVenta } from './data/Api'

function leerSesion() {
  const sesion = localStorage.getItem('usuario')
  return sesion ? JSON.parse(sesion) : null
}

function App() {
  const navigate = useNavigate()

  const [productos, setProductos] = useState(productosIniciales)
  const [carrito, setCarrito] = useState([])
  const [usuario, setUsuario] = useState(leerSesion)
  const [tema, setTema] = useState('claro')

  useEffect(() => {
    obtenerProductos()
      .then((lista) => setProductos(lista))
      .catch(() => console.error('No se pudo conectar con el backend'))
  }, [])

  const cambiarTema = () => {
    setTema(tema === 'claro' ? 'oscuro' : 'claro')
  }

  const iniciarSesion = (datosUsuario, token) => {
    localStorage.setItem('token', token)
    localStorage.setItem('usuario', JSON.stringify(datosUsuario))
    setUsuario(datosUsuario)
  }

  const cerrarSesion = () => {
    localStorage.removeItem('usuario')
    localStorage.removeItem('token')
    setUsuario(null)
    setCarrito([])
    navigate('/')
  }

  const agregarProducto = async (datos) => {
    const nuevo = await crearProducto(datos)
    setProductos([...productos, nuevo])
  }

  const editarProducto = async (id, datos) => {
    const actualizado = await actualizarProducto(id, datos)
    setProductos(productos.map((p) => (p.id === id ? actualizado : p)))
  }

  const borrarProducto = async (id) => {
    await eliminarProducto(id)
    setProductos(productos.filter((p) => p.id !== id))
  }

  const agregarAlCarrito = (producto, cantidad) => {
    const existe = carrito.find((item) => item.id === producto.id)
    if (existe) {
      setCarrito(carrito.map((item) =>
        item.id === producto.id ? { ...item, cantidad: item.cantidad + cantidad } : item
      ))
    } else {
      setCarrito([...carrito, {
        id: producto.id,
        titulo: producto.titulo,
        imagen: producto.imagen,
        precio: producto.precio,
        cantidad: cantidad,
      }])
    }
  }

  const quitarDelCarrito = (id) => {
    setCarrito(carrito.filter((item) => item.id !== id))
  }

  const confirmarCompra = async (despacho) => {
    const hoy = new Date().toISOString().slice(0, 10)
    for (const item of carrito) {
      await crearVenta({
        fecha: hoy,
        clienteId: usuario.id,
        productoId: item.id,
        cantidad: item.cantidad,
        total: item.precio * item.cantidad,
        medioPago: despacho.pago,
        direccion: despacho.direccion,
        comuna: despacho.comuna,
        horario: despacho.horario,
      })
    }
    setCarrito([])
  }

  return (
    <div className={tema === 'oscuro' ? 'app tema-oscuro' : 'app'}>
      <Header usuario={usuario} cerrarSesion={cerrarSesion} tema={tema} cambiarTema={cambiarTema} />

      <main id="contenido">
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/productos" element={<Productos productos={productos} />} />
          <Route path="/producto/:id" element={<Producto productos={productos} agregarAlCarrito={agregarAlCarrito} />} />
          <Route path="/login" element={<Login iniciarSesion={iniciarSesion} />} />
          <Route path="/registro" element={<Registro />} />
          <Route
            path="/carrito"
            element={
              <Carrito
                carrito={carrito}
                usuario={usuario}
                quitarDelCarrito={quitarDelCarrito}
                confirmarCompra={confirmarCompra}
              />
            }
          />
          <Route path="/perfil" element={<RutaPrivada><Perfil usuario={usuario} /></RutaPrivada>} />
          <Route
            path="/admin"
            element={
              <RutaPrivada rol="ADMIN">
                <Admin
                  productos={productos}
                  agregarProducto={agregarProducto}
                  editarProducto={editarProducto}
                  borrarProducto={borrarProducto}
                />
              </RutaPrivada>
            }
          />
          <Route path="*" element={<NoEncontrado />} />
        </Routes>
      </main>

      <Footer />
    </div>
  )
}

export default App
