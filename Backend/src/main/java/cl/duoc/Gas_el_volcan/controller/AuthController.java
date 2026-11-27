package cl.duoc.Gas_el_volcan.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.Gas_el_volcan.dto.LoginRequest;
import cl.duoc.Gas_el_volcan.dto.LoginResponse;
import cl.duoc.Gas_el_volcan.model.Cliente;
import cl.duoc.Gas_el_volcan.security.JwtUtil;
import cl.duoc.Gas_el_volcan.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Autenticación", description = "Inicio de sesión, registro y generación del token JWT")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final ClienteService clienteService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthController(ClienteService clienteService, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.clienteService = clienteService;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @Operation(summary = "Inicia sesión", description = "Valida el correo y la contraseña y retorna un token JWT con el rol del usuario")
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest login) {
        Cliente cliente = clienteService.buscarPorCorreo(login.getCorreo());
        if (cliente == null || !passwordEncoder.matches(login.getClave(), cliente.getClave())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        String token = jwtUtil.generarToken(cliente.getCorreo(), cliente.getRol());
        return ResponseEntity.ok(new LoginResponse(token, cliente));
    }

    @Operation(summary = "Registra un cliente", description = "Crea una cuenta nueva con rol USER")
    @PostMapping("/registro")
    public ResponseEntity<Cliente> registro(@RequestBody Cliente cliente) {
        if (clienteService.buscarPorCorreo(cliente.getCorreo()) != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        cliente.setRol("USER");
        Cliente nuevo = clienteService.guardar(cliente);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }
}
