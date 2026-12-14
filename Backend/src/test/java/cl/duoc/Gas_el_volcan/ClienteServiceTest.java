package cl.duoc.Gas_el_volcan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Locale;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import cl.duoc.Gas_el_volcan.model.Cliente;
import cl.duoc.Gas_el_volcan.repository.ClienteRepository;
import cl.duoc.Gas_el_volcan.service.ClienteService;
import net.datafaker.Faker;

@ExtendWith(MockitoExtension.class)
public class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private ClienteService clienteService;

    private final Faker faker = new Faker(Locale.forLanguageTag("es"));

    @Test
    void guardarClienteEncriptaLaClaveYAsignaRolUser() {
        Cliente cliente = new Cliente();
        cliente.setNombre(faker.name().firstName());
        cliente.setCorreo(faker.internet().emailAddress());
        cliente.setClave("cliente2026");
        when(passwordEncoder.encode("cliente2026")).thenReturn("$2a$10$claveEncriptada");
        when(clienteRepository.save(cliente)).thenReturn(cliente);

        Cliente guardado = clienteService.guardar(cliente);

        assertNotEquals("cliente2026", guardado.getClave());
        assertEquals("$2a$10$claveEncriptada", guardado.getClave());
        assertEquals("USER", guardado.getRol());
    }

    private Cliente crearCliente() {
        Cliente cliente = new Cliente();
        cliente.setId(1L);
        cliente.setNombre("Juan");
        cliente.setApellido("Pérez");
        cliente.setCorreo("juan.perez@gmail.com");
        cliente.setComuna("Chillán Viejo");
        cliente.setClave("$2a$10$claveAnterior");
        cliente.setRol("USER");
        return cliente;
    }

    @Test
    void guardarClienteRespetaElRolAdmin() {
        Cliente cliente = crearCliente();
        cliente.setRol("ADMIN");
        cliente.setClave("admin2026");
        when(passwordEncoder.encode("admin2026")).thenReturn("$2a$10$claveAdmin");
        when(clienteRepository.save(cliente)).thenReturn(cliente);

        Cliente guardado = clienteService.guardar(cliente);

        assertEquals("ADMIN", guardado.getRol());
        assertNull(guardado.getId());
    }

    @Test
    void buscarClientePorCorreo() {
        Cliente cliente = crearCliente();
        when(clienteRepository.findByCorreo("juan.perez@gmail.com")).thenReturn(Optional.of(cliente));

        Cliente encontrado = clienteService.buscarPorCorreo("juan.perez@gmail.com");

        assertEquals("Juan", encontrado.getNombre());
    }

    @Test
    void buscarCorreoQueNoExisteDevuelveNull() {
        when(clienteRepository.findByCorreo("nadie@volcan.cl")).thenReturn(Optional.empty());

        assertNull(clienteService.buscarPorCorreo("nadie@volcan.cl"));
    }

    @Test
    void actualizarSinClaveMantieneLaClaveAnterior() {
        Cliente existente = crearCliente();
        Cliente cambios = crearCliente();
        cambios.setComuna("Bulnes");
        cambios.setClave("");
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(clienteRepository.save(any(Cliente.class))).thenReturn(existente);

        Cliente actualizado = clienteService.actualizar(1L, cambios);

        assertEquals("Bulnes", actualizado.getComuna());
        assertEquals("$2a$10$claveAnterior", actualizado.getClave());
        verify(passwordEncoder, never()).encode(any());
    }

    @Test
    void actualizarConClaveNuevaLaEncripta() {
        Cliente existente = crearCliente();
        Cliente cambios = crearCliente();
        cambios.setClave("nuevaClave2026");
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(passwordEncoder.encode("nuevaClave2026")).thenReturn("$2a$10$claveNueva");
        when(clienteRepository.save(any(Cliente.class))).thenReturn(existente);

        Cliente actualizado = clienteService.actualizar(1L, cambios);

        assertEquals("$2a$10$claveNueva", actualizado.getClave());
    }

    @Test
    void actualizarClienteQueNoExisteDevuelveNull() {
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(clienteService.actualizar(99L, crearCliente()));
    }

    @Test
    void eliminarCliente() {
        clienteService.eliminar(1L);

        verify(clienteRepository).deleteById(1L);
    }
}
