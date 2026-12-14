package cl.duoc.Gas_el_volcan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;

import cl.duoc.Gas_el_volcan.controller.AuthController;
import cl.duoc.Gas_el_volcan.dto.LoginRequest;
import cl.duoc.Gas_el_volcan.dto.LoginResponse;
import cl.duoc.Gas_el_volcan.model.Cliente;
import cl.duoc.Gas_el_volcan.security.JwtUtil;
import cl.duoc.Gas_el_volcan.service.ClienteService;

@ExtendWith(MockitoExtension.class)
public class AuthControllerTest {

    @Mock
    private ClienteService clienteService;

    @Mock
    private PasswordEncoder passwordEncoder;

    private final JwtUtil jwtUtil = new JwtUtil("GasElVolcanClaveSecretaParaFirmarTokensJWT2026", 3600000);

    private AuthController authController;

    @BeforeEach
    void preparar() {
        authController = new AuthController(clienteService, jwtUtil, passwordEncoder);
    }

    private Cliente crearAdmin() {
        Cliente cliente = new Cliente();
        cliente.setId(3L);
        cliente.setNombre("Administradora");
        cliente.setCorreo("admin@volcan.cl");
        cliente.setClave("$2a$10$claveAdmin");
        cliente.setRol("ADMIN");
        return cliente;
    }

    @Test
    void loginCorrectoEntregaTokenConElRol() {
        when(clienteService.buscarPorCorreo("admin@volcan.cl")).thenReturn(crearAdmin());
        when(passwordEncoder.matches("admin2026", "$2a$10$claveAdmin")).thenReturn(true);

        ResponseEntity<LoginResponse> respuesta = authController.login(new LoginRequest("admin@volcan.cl", "admin2026"));

        assertEquals(200, respuesta.getStatusCode().value());
        assertNotNull(respuesta.getBody().getToken());
        assertEquals("ADMIN", jwtUtil.obtenerRol(respuesta.getBody().getToken()));
    }

    @Test
    void loginConClaveIncorrectaResponde401() {
        when(clienteService.buscarPorCorreo("admin@volcan.cl")).thenReturn(crearAdmin());
        when(passwordEncoder.matches("claveMala1", "$2a$10$claveAdmin")).thenReturn(false);

        ResponseEntity<LoginResponse> respuesta = authController.login(new LoginRequest("admin@volcan.cl", "claveMala1"));

        assertEquals(401, respuesta.getStatusCode().value());
    }

    @Test
    void loginConCorreoInexistenteResponde401() {
        when(clienteService.buscarPorCorreo("nadie@volcan.cl")).thenReturn(null);

        ResponseEntity<LoginResponse> respuesta = authController.login(new LoginRequest("nadie@volcan.cl", "clave12345"));

        assertEquals(401, respuesta.getStatusCode().value());
    }

    @Test
    void registroConCorreoRepetidoResponde409() {
        Cliente nuevo = new Cliente();
        nuevo.setCorreo("admin@volcan.cl");
        when(clienteService.buscarPorCorreo("admin@volcan.cl")).thenReturn(crearAdmin());

        ResponseEntity<Cliente> respuesta = authController.registro(nuevo);

        assertEquals(409, respuesta.getStatusCode().value());
        verify(clienteService, never()).guardar(any(Cliente.class));
    }

    @Test
    void registroNuevoQuedaComoUserYResponde201() {
        Cliente nuevo = new Cliente();
        nuevo.setCorreo("ana.soto@gmail.com");
        nuevo.setRol("ADMIN");
        when(clienteService.buscarPorCorreo("ana.soto@gmail.com")).thenReturn(null);
        when(clienteService.guardar(nuevo)).thenReturn(nuevo);

        ResponseEntity<Cliente> respuesta = authController.registro(nuevo);

        assertEquals(201, respuesta.getStatusCode().value());
        assertEquals("USER", respuesta.getBody().getRol());
    }
}
