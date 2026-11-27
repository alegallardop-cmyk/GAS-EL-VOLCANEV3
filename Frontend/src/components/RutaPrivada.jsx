import { Navigate } from 'react-router-dom'

function RutaPrivada({ children, rol }) {
  const token = localStorage.getItem('token')
  const sesion = localStorage.getItem('usuario')

  if (!token || !sesion) {
    return <Navigate to="/login" replace />
  }

  const usuario = JSON.parse(sesion)
  if (rol && usuario.rol !== rol) {
    return <Navigate to="/" replace />
  }

  return children
}

export default RutaPrivada
