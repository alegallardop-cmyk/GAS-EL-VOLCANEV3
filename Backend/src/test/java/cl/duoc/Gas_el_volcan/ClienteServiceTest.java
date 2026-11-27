package cl.duoc.Gas_el_volcan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.mockito.Mockito.when;

import java.util.Locale;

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
}
