import { render, screen, fireEvent } from '@testing-library/react'
import { MemoryRouter, Routes, Route } from 'react-router-dom'

import Admin from '../views/Admin'
import Header from './Header'
import Home from '../views/Home'
import Producto from '../views/Producto'
import { productosIniciales } from '../data/Productos'
import { obtenerClientes, obtenerVentas } from '../data/Api'

vi.mock('../data/Api', () => ({
  obtenerClientes: vi.fn(),
  obtenerVentas: vi.fn(),
  mensajeDeError: vi.fn(() => 'No tienes permisos para esta acción'),
}))

const clientes = [{ id: 1, nombre: 'Juan', apellido: 'Pérez', correo: 'juan.perez@gmail.com', comuna: 'Chillán Viejo', rol: 'USER' }]
const ventas = [{ id: 1, fecha: '2026-11-10', clienteId: 1, productoId: 2, cantidad: 2, total: 33980, comuna: 'Chillán Viejo', medioPago: 'Efectivo al recibir' }]

const mostrarAdmin = (acciones = {}) =>
  render(
    <Admin
      productos={productosIniciales}
      agregarProducto={acciones.agregar || vi.fn()}
      editarProducto={acciones.editar || vi.fn()}
      borrarProducto={acciones.borrar || vi.fn()}
    />
  )

describe('Panel de control y páginas principales', () => {
  beforeEach(() => {
    vi.clearAllMocks()
    obtenerClientes.mockResolvedValue(clientes)
    obtenerVentas.mockResolvedValue(ventas)
  })

  it('34. El Panel carga las ventas y los clientes desde la API', async () => {
    mostrarAdmin()

    expect(await screen.findByText('juan.perez@gmail.com')).toBeInTheDocument()
    expect(screen.getByText('Efectivo al recibir')).toBeInTheDocument()
  })

  it('35. El Panel muestra un mensaje si la API rechaza la carga (403)', async () => {
    obtenerClientes.mockRejectedValue({ response: { status: 403 } })
    mostrarAdmin()

    expect(await screen.findByText('No tienes permisos para esta acción')).toBeInTheDocument()
  })

  it('36. Eliminar un producto pide confirmación y muestra "Producto eliminado"', async () => {
    const borrar = vi.fn().mockResolvedValue()
    vi.spyOn(window, 'confirm').mockReturnValue(true)
    mostrarAdmin({ borrar })

    fireEvent.click(screen.getAllByText('Eliminar')[0])

    expect(await screen.findByText('Producto eliminado')).toBeInTheDocument()
    expect(borrar).toHaveBeenCalledWith(productosIniciales[0].id)
  })

  it('37. Editar carga el producto en el formulario y guarda los cambios', async () => {
    const editar = vi.fn().mockResolvedValue()
    mostrarAdmin({ editar })

    fireEvent.click(screen.getAllByText('Editar')[1])
    expect(screen.getByText('Editar producto')).toBeInTheDocument()
    fireEvent.change(screen.getByLabelText('Kilos de gas:'), { target: { value: '11' } })
    fireEvent.change(screen.getByLabelText('Precio (CLP):'), { target: { value: '17990' } })
    fireEvent.click(screen.getByText('Guardar cambios'))

    expect(await screen.findByText('Producto actualizado')).toBeInTheDocument()
    expect(editar).toHaveBeenCalledWith(productosIniciales[1].id, expect.objectContaining({ precio: '17990' }))
  })

  it('38. El encabezado y la página de inicio se muestran correctamente', () => {
    render(
      <MemoryRouter>
        <Header usuario={null} cerrarSesion={() => {}} tema="claro" cambiarTema={() => {}} />
        <Home />
      </MemoryRouter>
    )

    expect(screen.getByRole('heading', { name: 'Gas El Volcán' })).toBeInTheDocument()
    expect(screen.getByText('¿Por qué elegirnos?')).toBeInTheDocument()
  })

  it('39. Un producto que no existe muestra la página 404', () => {
    render(
      <MemoryRouter initialEntries={['/producto/99']}>
        <Routes>
          <Route path="/producto/:id" element={<Producto productos={productosIniciales} agregarAlCarrito={() => {}} />} />
        </Routes>
      </MemoryRouter>
    )

    expect(screen.getByText('Error 404 - Página no encontrada')).toBeInTheDocument()
  })
})
