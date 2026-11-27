import { render, screen, fireEvent } from '@testing-library/react'
import { MemoryRouter, Routes, Route } from 'react-router-dom'

import FormularioLogin from './FormularioLogin'
import RutaPrivada from './RutaPrivada'

vi.mock('../data/Api', () => ({
  iniciarSesionApi: vi.fn().mockResolvedValue(null),
}))

describe('Sesión y rutas privadas', () => {
  beforeEach(() => {
    localStorage.clear()
  })

  it('9. Login muestra un error si las credenciales no existen', async () => {
    render(<FormularioLogin iniciarSesion={() => {}} />)
    fireEvent.change(screen.getByLabelText('Correo electrónico:'), { target: { value: 'nadie@volcan.cl' } })
    fireEvent.change(screen.getByLabelText('Contraseña:'), { target: { value: 'clave12345' } })

    fireEvent.click(screen.getByText('Iniciar sesión'))

    expect(await screen.findByText('Correo o contraseña incorrectos')).toBeInTheDocument()
  })

  it('10. RutaPrivada redirige al login si no hay sesión en localStorage', () => {
    render(
      <MemoryRouter initialEntries={['/admin']}>
        <Routes>
          <Route path="/admin" element={<RutaPrivada><p>Panel de control</p></RutaPrivada>} />
          <Route path="/login" element={<p>Pantalla de login</p>} />
        </Routes>
      </MemoryRouter>
    )

    expect(screen.getByText('Pantalla de login')).toBeInTheDocument()
    expect(screen.queryByText('Panel de control')).not.toBeInTheDocument()
  })

  it('11. RutaPrivada no deja entrar al Panel a un usuario con rol USER', () => {
    localStorage.setItem('token', 'token-de-prueba')
    localStorage.setItem('usuario', JSON.stringify({ correo: 'juan.perez@gmail.com', rol: 'USER' }))

    render(
      <MemoryRouter initialEntries={['/admin']}>
        <Routes>
          <Route path="/admin" element={<RutaPrivada rol="ADMIN"><p>Panel de control</p></RutaPrivada>} />
          <Route path="/" element={<p>Página de inicio</p>} />
        </Routes>
      </MemoryRouter>
    )

    expect(screen.getByText('Página de inicio')).toBeInTheDocument()
    expect(screen.queryByText('Panel de control')).not.toBeInTheDocument()
  })
})
