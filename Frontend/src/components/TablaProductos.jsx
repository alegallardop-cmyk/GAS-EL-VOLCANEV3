import Table from 'react-bootstrap/Table'
import Button from 'react-bootstrap/Button'
import { formatearPrecio } from '../data/Validaciones'

function TablaProductos({ productos, editar, eliminar }) {
  return (
    <Table striped bordered hover responsive>
      <thead>
        <tr>
          <th>ID</th>
          <th>Producto</th>
          <th>Kilos</th>
          <th>Categoría</th>
          <th>Precio</th>
          <th>Acciones</th>
        </tr>
      </thead>
      <tbody>
        {productos.map((p) => (
          <tr key={p.id}>
            <td>{p.id}</td>
            <td>{p.titulo}</td>
            <td>{p.kilos}</td>
            <td>{p.categoria}</td>
            <td>{formatearPrecio(p.precio)}</td>
            <td>
              <Button variant="outline-dark" size="sm" className="me-2" onClick={() => editar(p)}>
                Editar
              </Button>
              <Button variant="outline-danger" size="sm" onClick={() => eliminar(p)}>
                Eliminar
              </Button>
            </td>
          </tr>
        ))}
      </tbody>
    </Table>
  )
}

export default TablaProductos
