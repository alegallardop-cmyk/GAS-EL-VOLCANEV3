import Table from 'react-bootstrap/Table'

function TablaClientes({ clientes }) {
  return (
    <Table striped bordered hover responsive>
      <thead>
        <tr>
          <th>ID</th>
          <th>Nombre</th>
          <th>Correo</th>
          <th>Comuna</th>
          <th>Rol</th>
        </tr>
      </thead>
      <tbody>
        {clientes.map((c) => (
          <tr key={c.id}>
            <td>{c.id}</td>
            <td>{c.nombre} {c.apellido}</td>
            <td>{c.correo}</td>
            <td>{c.comuna}</td>
            <td>{c.rol}</td>
          </tr>
        ))}
      </tbody>
    </Table>
  )
}

export default TablaClientes
