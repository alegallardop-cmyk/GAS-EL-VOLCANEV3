import { useState } from 'react'
import Form from 'react-bootstrap/Form'
import Button from 'react-bootstrap/Button'
import { validarProducto } from '../data/Validaciones'
import { mensajeDeError } from '../data/Api'

const vacio = {
  titulo: '',
  kilos: '',
  precio: '',
  categoria: 'Residencial',
  descripcion: '',
  uso: '',
}

function FormularioProducto({ productoInicial, guardarProducto, cancelar }) {
  const inicial = productoInicial
    ? {
        titulo: productoInicial.titulo,
        kilos: productoInicial.kilos,
        precio: productoInicial.precio,
        categoria: productoInicial.categoria,
        descripcion: productoInicial.descripcion || '',
        uso: productoInicial.uso || '',
      }
    : vacio
  const [datos, setDatos] = useState(inicial)
  const [errores, setErrores] = useState({})
  const [mensajeError, setMensajeError] = useState('')

  const cambiar = (e) => {
    setDatos({ ...datos, [e.target.name]: e.target.value })
  }

  const enviar = async (e) => {
    e.preventDefault()
    setMensajeError('')
    const nuevosErrores = validarProducto(datos)
    setErrores(nuevosErrores)
    if (Object.keys(nuevosErrores).length > 0) return

    try {
      await guardarProducto(datos)
      setDatos(vacio)
    } catch (error) {
      setMensajeError(mensajeDeError(error))
    }
  }

  return (
    <Form noValidate autoComplete="off" onSubmit={enviar}>
      <Form.Group className="mb-3" controlId="formTitulo">
        <Form.Label>Nombre del producto:</Form.Label>
        <Form.Control type="text" name="titulo" placeholder="Ej: Cilindro de gas 45 kg"
          value={datos.titulo} onChange={cambiar} isInvalid={!!errores.titulo} />
        <Form.Control.Feedback type="invalid">{errores.titulo}</Form.Control.Feedback>
      </Form.Group>

      <Form.Group className="mb-3" controlId="formKilos">
        <Form.Label>Kilos de gas:</Form.Label>
        <Form.Control type="number" name="kilos" placeholder="Ej: 45"
          value={datos.kilos} onChange={cambiar} isInvalid={!!errores.kilos} />
        <Form.Control.Feedback type="invalid">{errores.kilos}</Form.Control.Feedback>
      </Form.Group>

      <Form.Group className="mb-3" controlId="formPrecio">
        <Form.Label>Precio (CLP):</Form.Label>
        <Form.Control type="number" name="precio" placeholder="Ej: 59990"
          value={datos.precio} onChange={cambiar} isInvalid={!!errores.precio} />
        <Form.Control.Feedback type="invalid">{errores.precio}</Form.Control.Feedback>
      </Form.Group>

      <Form.Group className="mb-3" controlId="formCategoria">
        <Form.Label>Categoría:</Form.Label>
        <Form.Select name="categoria" value={datos.categoria} onChange={cambiar}>
          <option value="Residencial">Residencial</option>
          <option value="Comercial">Comercial</option>
        </Form.Select>
      </Form.Group>

      <Form.Group className="mb-3" controlId="formDescripcion">
        <Form.Label>Descripción:</Form.Label>
        <Form.Control as="textarea" rows={2} name="descripcion" placeholder="Descripción breve del producto"
          value={datos.descripcion} onChange={cambiar} isInvalid={!!errores.descripcion} />
        <Form.Control.Feedback type="invalid">{errores.descripcion}</Form.Control.Feedback>
      </Form.Group>

      <Form.Group className="mb-3" controlId="formUso">
        <Form.Label>Uso recomendado:</Form.Label>
        <Form.Control type="text" name="uso" placeholder="Ej: Restaurantes y calderas" list="usos-sugeridos"
          value={datos.uso} onChange={cambiar} />
        <datalist id="usos-sugeridos">
          <option value="Cocinas pequeñas y calefont" />
          <option value="Cocinas, calefont y estufas" />
          <option value="Locales comerciales y restaurantes" />
          <option value="Calderas y uso industrial" />
        </datalist>
        <Form.Text muted>Escribe o elige una sugerencia de la lista.</Form.Text>
      </Form.Group>

      {mensajeError && <p className="mensaje-error">{mensajeError}</p>}

      <Button variant="dark" type="submit" className="me-2">
        {productoInicial ? 'Guardar cambios' : 'Agregar producto'}
      </Button>
      {productoInicial && (
        <Button variant="secondary" type="button" onClick={cancelar}>Cancelar</Button>
      )}
    </Form>
  )
}

export default FormularioProducto
