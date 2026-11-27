import Table from 'react-bootstrap/Table'
import { formatearPrecio } from '../data/Validaciones'

function TablaVentas({ ventas }) {
  return (
    <Table striped bordered hover responsive>
      <thead>
        <tr>
          <th>ID</th>
          <th>Fecha</th>
          <th>Cliente</th>
          <th>Producto</th>
          <th>Cantidad</th>
          <th>Total</th>
          <th>Comuna</th>
          <th>Pago</th>
        </tr>
      </thead>
      <tbody>
        {ventas.map((v) => (
          <tr key={v.id}>
            <td>{v.id}</td>
            <td>{v.fecha}</td>
            <td>{v.clienteId}</td>
            <td>{v.productoId}</td>
            <td>{v.cantidad}</td>
            <td>{formatearPrecio(v.total)}</td>
            <td>{v.comuna}</td>
            <td>{v.medioPago}</td>
          </tr>
        ))}
      </tbody>
    </Table>
  )
}

export default TablaVentas
