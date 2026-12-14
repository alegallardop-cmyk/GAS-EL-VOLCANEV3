import { render, screen, fireEvent } from '@testing-library/react'

import FormularioRegistro from './FormularioRegistro'
import FormularioCheckout from './FormularioCheckout'
import FormularioProducto from './FormularioProducto'
import { registrarCliente } from '../data/Api'

vi.mock('../data/Api', () => ({
  registrarCliente: vi.fn(),
  mensajeDeError: vi.fn(() => 'No se pudo conectar con el servidor'),
}))

const escribir = (etiqueta, valor) => {
  fireEvent.change(screen.getByLabelText(etiqueta), { target: { value: valor } })
}

const completarRegistro = () => {
  escribir('Nombre:', 'Ana')
  escribir('Apellido:', 'Soto')
  escribir('Correo electrónico:', 'ana.soto@gmail.com')
  escribir('Teléfono:', '987654321')
  escribir('Dirección de despacho:', 'Los Carrera 820')
  escribir('Comuna:', 'Chillán')
  escribir('Fecha de nacimiento:', '1990-05-10')
  escribir('Contraseña:', 'clave12345')
  escribir('Confirmar contraseña:', 'clave12345')
}

describe('Formularios con validación', () => {
  beforeEach(() => {
    vi.clearAllMocks()
  })

  it('21. Registro enviado vacío muestra los errores y no llama a la API', () => {
    render(<FormularioRegistro />)

    fireEvent.click(screen.getByText('Crear cuenta'))

    expect(screen.getByText('El nombre debe contener solo letras')).toBeInTheDocument()
    expect(screen.getByText('El teléfono debe tener 9 dígitos y empezar con 9')).toBeInTheDocument()
    expect(screen.getByText('Seleccione su comuna')).toBeInTheDocument()
    expect(registrarCliente).not.toHaveBeenCalled()
  })

  it('22. Registro con datos válidos crea la cuenta', async () => {
    registrarCliente.mockResolvedValue('ok')
    render(<FormularioRegistro />)

    completarRegistro()
    fireEvent.click(screen.getByText('Crear cuenta'))

    expect(await screen.findByText(/Cuenta creada correctamente, Ana/)).toBeInTheDocument()
    expect(registrarCliente).toHaveBeenCalledWith(expect.objectContaining({ correo: 'ana.soto@gmail.com', clave: 'clave12345' }))
  })

  it('23. Registro con un correo ya registrado muestra el aviso', async () => {
    registrarCliente.mockResolvedValue('existe')
    render(<FormularioRegistro />)

    completarRegistro()
    fireEvent.click(screen.getByText('Crear cuenta'))

    expect(await screen.findByText('Ya existe una cuenta con ese correo')).toBeInTheDocument()
  })

  it('24. Despacho enviado vacío muestra errores y no confirma el pedido', () => {
    const confirmarPedido = vi.fn()
    render(<FormularioCheckout confirmarPedido={confirmarPedido} />)

    fireEvent.click(screen.getByText('Confirmar pedido'))

    expect(screen.getByText('Seleccione la comuna de despacho')).toBeInTheDocument()
    expect(screen.getByText('Seleccione un horario de entrega')).toBeInTheDocument()
    expect(confirmarPedido).not.toHaveBeenCalled()
  })

  it('25. Despacho con datos válidos confirma el pedido', () => {
    const confirmarPedido = vi.fn()
    render(<FormularioCheckout confirmarPedido={confirmarPedido} />)

    escribir('Nombre de quien recibe:', 'Juan Pérez')
    escribir('Teléfono de contacto:', '987654321')
    escribir('Dirección de despacho:', 'Calle Arauco 456')
    escribir('Comuna:', 'Chillán Viejo')
    escribir('Horario de entrega:', 'Mañana (9:00 a 13:00)')
    escribir('Medio de pago:', 'Transferencia')
    fireEvent.click(screen.getByText('Confirmar pedido'))

    expect(confirmarPedido).toHaveBeenCalledWith(expect.objectContaining({ comuna: 'Chillán Viejo', pago: 'Transferencia' }))
  })

  it('26. Producto con nombre corto y descripción vacía no se guarda', () => {
    const guardarProducto = vi.fn()
    render(<FormularioProducto guardarProducto={guardarProducto} />)

    escribir('Nombre del producto:', 'Ci')
    fireEvent.click(screen.getByText('Agregar producto'))

    expect(screen.getByText('El nombre debe tener al menos 3 caracteres')).toBeInTheDocument()
    expect(screen.getByText('La descripción debe tener al menos 10 caracteres')).toBeInTheDocument()
    expect(guardarProducto).not.toHaveBeenCalled()
  })

  it('27. Producto válido se envía y muestra error si el servidor falla', async () => {
    const guardarProducto = vi.fn().mockRejectedValue({})
    render(<FormularioProducto guardarProducto={guardarProducto} />)

    escribir('Nombre del producto:', 'Cilindro de gas 45 kg')
    escribir('Kilos de gas:', '45')
    escribir('Precio (CLP):', '59990')
    escribir('Descripción:', 'Para uso industrial y restaurantes')
    fireEvent.click(screen.getByText('Agregar producto'))

    expect(await screen.findByText('No se pudo conectar con el servidor')).toBeInTheDocument()
    expect(guardarProducto).toHaveBeenCalled()
  })
})
