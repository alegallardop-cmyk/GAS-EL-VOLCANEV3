package cl.duoc.Gas_el_volcan.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import cl.duoc.Gas_el_volcan.model.Cliente;
import cl.duoc.Gas_el_volcan.repository.ClienteRepository;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;

    public ClienteService(ClienteRepository clienteRepository, PasswordEncoder passwordEncoder) {
        this.clienteRepository = clienteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Cliente> obtenerTodos() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id).orElse(null);
    }

    public Cliente buscarPorCorreo(String correo) {
        return clienteRepository.findByCorreo(correo).orElse(null);
    }

    public Cliente guardar(Cliente cliente) {
        cliente.setId(null);
        cliente.setClave(passwordEncoder.encode(cliente.getClave()));
        if (cliente.getRol() == null) {
            cliente.setRol("USER");
        }
        return clienteRepository.save(cliente);
    }

    public Cliente actualizar(Long id, Cliente cliente) {
        Cliente clienteExistente = clienteRepository.findById(id).orElse(null);
        if (clienteExistente == null) {
            return null;
        }
        clienteExistente.setNombre(cliente.getNombre());
        clienteExistente.setApellido(cliente.getApellido());
        clienteExistente.setCorreo(cliente.getCorreo());
        clienteExistente.setTelefono(cliente.getTelefono());
        clienteExistente.setDireccion(cliente.getDireccion());
        clienteExistente.setComuna(cliente.getComuna());
        clienteExistente.setTipoCliente(cliente.getTipoCliente());
        if (cliente.getRol() != null) {
            clienteExistente.setRol(cliente.getRol());
        }
        if (cliente.getClave() != null && !cliente.getClave().isEmpty()) {
            clienteExistente.setClave(passwordEncoder.encode(cliente.getClave()));
        }
        return clienteRepository.save(clienteExistente);
    }

    public void eliminar(Long id) {
        clienteRepository.deleteById(id);
    }
}
