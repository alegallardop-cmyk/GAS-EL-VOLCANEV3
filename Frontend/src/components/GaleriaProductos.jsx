import Row from 'react-bootstrap/Row'
import Col from 'react-bootstrap/Col'
import TarjetaProducto from './TarjetaProducto'

function GaleriaProductos({ productos }) {
  return (
    <Row xs={1} sm={2} lg={3} className="g-3 justify-content-center">
      {productos.map((producto) => (
        <Col key={producto.id} className="d-flex justify-content-center">
          <TarjetaProducto
            id={producto.id}
            imagen={producto.imagen}
            titulo={producto.titulo}
            descripcion={producto.descripcion}
            precio={producto.precio}
          />
        </Col>
      ))}
    </Row>
  )
}

export default GaleriaProductos
