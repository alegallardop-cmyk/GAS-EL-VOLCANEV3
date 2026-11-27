import { useState, useEffect } from 'react'
import Seccion from '../components/Seccion'
import FormularioProducto from '../components/FormularioProducto'
import TablaProductos from '../components/TablaProductos'
import TablaClientes from '../components/TablaClientes'
import TablaVentas from '../components/TablaVentas'
import { obtenerClientes, obtenerVentas, mensajeDeError } from '../data/Api'

function Admin({ productos, agregarProducto, editarProducto, borrarProducto }) {
  const [productoEditando, setProductoEditando] = useState(null)
  const [clientes, setClientes] = useState([])
  const [ventas, setVentas] = useState([])
  const [mensaje, setMensaje] = useState('')
  const [mensajeError, setMensajeError] = useState('')

  useEffect(() => {
    obtenerClientes()
      .then((lista) => setClientes(lista))
      .catch((error) => setMensajeError(mensajeDeError(error)))
    obtenerVentas()
      .then((lista) => setVentas(lista))
      .catch((error) => setMensajeError(mensajeDeError(error)))
  }, [])

  const guardarProducto = async (datos) => {
    setMensaje('')
    setMensajeError('')
    if (productoEditando) {
      await editarProducto(productoEditando.id, datos)
      setMensaje('Producto actualizado')
      setProductoEditando(null)
    } else {
      await agregarProducto(datos)
      setMensaje('Producto agregado al catálogo')
    }
  }

  const eliminar = async (producto) => {
    if (!window.confirm('¿Eliminar ' + producto.titulo + '?')) return
    setMensaje('')
    setMensajeError('')
    try {
      await borrarProducto(producto.id)
      setMensaje('Producto eliminado')
    } catch (error) {
      setMensajeError(mensajeDeError(error))
    }
  }

  return (
    <>
      <Seccion id="form-producto" titulo={productoEditando ? 'Editar producto' : 'Agregar producto al catálogo'}>
        <FormularioProducto
          key={productoEditando ? productoEditando.id : 'nuevo'}
          productoInicial={productoEditando}
          guardarProducto={guardarProducto}
          cancelar={() => setProductoEditando(null)}
        />
        {mensaje && <p className="mensaje-exito mt-3">{mensaje}</p>}
        {mensajeError && <p className="mensaje-error mt-3">{mensajeError}</p>}
      </Seccion>

      <Seccion id="lista-productos" titulo="Productos">
        <TablaProductos productos={productos} editar={setProductoEditando} eliminar={eliminar} />
      </Seccion>

      <Seccion id="lista-ventas" titulo="Ventas">
        <TablaVentas ventas={ventas} />
      </Seccion>

      <Seccion id="lista-clientes" titulo="Clientes">
        <TablaClientes clientes={clientes} />
      </Seccion>
    </>
  )
}

export default Admin
