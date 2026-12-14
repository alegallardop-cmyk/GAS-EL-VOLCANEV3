import { render, screen, fireEvent } from '@testing-library/react'
import { MemoryRouter } from 'react-router-dom'

import MenuNavegacion from './MenuNavegacion'
import TablaProductos from './TablaProductos'
import Carrito from '../views/Carrito'
import Perfil from '../views/Perfil'
import { itemsMenu } from '../data/Menu'
import { productosIniciales } from '../data/Productos'

const mostrarMenu = (usuario) =>
  render(
    <MemoryRouter>
      <MenuNavegacion itemsMenu={itemsMenu} usuario={usuario} cerrarSesion={() => {}} />
    </MemoryRouter>
  )

describe('Navegación y pantallas según el rol', () => {
  it('28. Sin sesión el menú muestra Iniciar sesión y Registrarse, pero no el Panel', () => {
    mostrarMenu(null)

    expect(screen.getByText('Iniciar sesión')).toBeInTheDocument()
    expect(screen.getByText('Registrarse')).toBeInTheDocument()
    expect(screen.queryByText('Panel de control')).not.toBeInTheDocument()
  })

  it('29. Un cliente (USER) ve Mi perfil y Cerrar sesión, pero no el Panel', () => {
    mostrarMenu({ nombre: 'Juan', rol: 'USER' })

    expect(screen.getByText('Mi perfil')).toBeInTheDocument()
    expect(screen.getByText('Cerrar sesión')).toBeInTheDocument()
    expect(screen.queryByText('Panel de control')).not.toBeInTheDocument()
  })

  it('30. La administradora (ADMIN) ve el Panel de control', () => {
    mostrarMenu({ nombre: 'Administradora', rol: 'ADMIN' })

    expect(screen.getByText('Panel de control')).toBeInTheDocument()
    expect(screen.queryByText('Iniciar sesión')).not.toBeInTheDocument()
  })

  it('31. La tabla de productos llama a editar y eliminar con el producto elegido', () => {
    const editar = vi.fn()
    const eliminar = vi.fn()
    render(<TablaProductos productos={productosIniciales} editar={editar} eliminar={eliminar} />)

    fireEvent.click(screen.getAllByText('Editar')[0])
    fireEvent.click(screen.getAllByText('Eliminar')[1])

    expect(editar).toHaveBeenCalledWith(productosIniciales[0])
    expect(eliminar).toHaveBeenCalledWith(productosIniciales[1])
  })

  it('32. El carrito pide iniciar sesión antes de confirmar el pedido', () => {
    const carrito = [{ id: 1, titulo: 'Cilindro de gas 5 kg', imagen: 'cilindro.png', precio: 9990, cantidad: 2 }]
    render(
      <MemoryRouter>
        <Carrito carrito={carrito} usuario={null} quitarDelCarrito={() => {}} confirmarCompra={() => {}} />
      </MemoryRouter>
    )

    expect(screen.getByText('Total a pagar:')).toHaveTextContent('$19.980')
    expect(screen.getByText('iniciar sesión')).toBeInTheDocument()
    expect(screen.queryByText('Confirmar pedido')).not.toBeInTheDocument()
  })

  it('33. Mi perfil muestra los datos y el rol del usuario', () => {
    render(<Perfil usuario={{ nombre: 'Juan', apellido: 'Pérez', correo: 'juan.perez@gmail.com', rol: 'USER' }} />)

    expect(screen.getByText(/juan.perez@gmail.com/)).toBeInTheDocument()
    expect(screen.getByText('Cliente')).toBeInTheDocument()
  })
})
