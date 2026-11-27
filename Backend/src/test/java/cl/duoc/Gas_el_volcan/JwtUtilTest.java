package cl.duoc.Gas_el_volcan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Locale;

import org.junit.jupiter.api.Test;

import cl.duoc.Gas_el_volcan.security.JwtUtil;
import net.datafaker.Faker;

public class JwtUtilTest {

    private final JwtUtil jwtUtil = new JwtUtil("GasElVolcanClaveSecretaParaFirmarTokensJWT2026", 3600000);
    private final Faker faker = new Faker(Locale.forLanguageTag("es"));

    @Test
    void generarYLeerToken() {
        String correo = faker.internet().emailAddress();

        String token = jwtUtil.generarToken(correo, "USER");

        assertTrue(jwtUtil.validarToken(token));
        assertEquals(correo, jwtUtil.obtenerCorreo(token));
    }

    @Test
    void tokenGuardaElRol() {
        String token = jwtUtil.generarToken("admin@volcan.cl", "ADMIN");

        String rol = jwtUtil.obtenerRol(token);

        assertEquals("ADMIN", rol);
    }

    @Test
    void rechazarTokenInvalido() {
        String tokenFalso = "token.que.no.es.valido";

        boolean valido = jwtUtil.validarToken(tokenFalso);

        assertFalse(valido);
    }
}
