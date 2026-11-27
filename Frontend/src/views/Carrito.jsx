import { useState } from 'react'
import { Link } from 'react-router-dom'
import Seccion from '../components/Seccion'
import ResumenCarrito from '../components/ResumenCarrito'
import FormularioCheckout from '../components/FormularioCheckout'
import { mensajeDeError } from '../data/Api'

function Carrito({ carrito, usuario, quitarDelCarrito, confirmarCompra }) {
  const [pedidoConfirmado, setPedidoConfirmado] = useState(false)
  const [mensajeError, setMensajeError] = useState('')

  const confirmarPedido = async (datosDespacho) => {
    setMensajeError('')
    try {
      await confirmarCompra(datosDespacho)
      setPedidoConfirmado(true)
    } catch (error) {
      setMensajeError(mensajeDeError(error))
    }
  }

  if (pedidoConfirmado) {
    return (
      <Seccion titulo="Pedido recibido">
        <p className="mensaje-exito">Tu pedido fue recibido correctamente.</p>
        <p><Link to="/productos">Volver a productos</Link></p>
      </Seccion>
    )
  }

  if (carrito.length === 0) {
    return (
      <Seccion titulo="Tu carrito">
        <p>Tu carrito está vacío.</p>
        <p><Link to="/productos">Ver productos</Link></p>
      </Seccion>
    )
  }

  return (
    <>
      <Seccion titulo="Tu carrito">
        <ResumenCarrito carrito={carrito} quitarDelCarrito={quitarDelCarrito} />
      </Seccion>

      <Seccion titulo="Datos de despacho y pago">
        {usuario ? (
          <>
            <FormularioCheckout confirmarPedido={confirmarPedido} />
            {mensajeError && <p className="mensaje-error mt-3">{mensajeError}</p>}
          </>
        ) : (
          <p>
            Para confirmar tu pedido debes <Link to="/login">iniciar sesión</Link> o{' '}
            <Link to="/registro">crear una cuenta</Link>.
          </p>
        )}
      </Seccion>
    </>
  )
}

export default Carrito
