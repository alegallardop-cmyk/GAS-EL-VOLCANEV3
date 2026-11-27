import { NavLink } from 'react-router-dom'

function MenuNavegacion({ itemsMenu, usuario, cerrarSesion }) {
  const itemsVisibles = itemsMenu.filter((item) => {
    if (item.publico) return usuario === null
    if (item.privado) return usuario !== null
    if (item.rol) return usuario !== null && usuario.rol === item.rol
    return true
  })

  return (
    <nav id="menu-principal">
      <ul>
        {itemsVisibles.map((item) => (
          <li key={item.href}>
            <NavLink
              to={item.href}
              end
              className={({ isActive }) => (isActive ? 'activo' : '')}
            >
              {item.label}
            </NavLink>
          </li>
        ))}

        {usuario !== null && (
          <li>
            <button type="button" className="btn-salir" onClick={cerrarSesion}>
              Cerrar sesión
            </button>
          </li>
        )}
      </ul>
    </nav>
  )
}

export default MenuNavegacion
