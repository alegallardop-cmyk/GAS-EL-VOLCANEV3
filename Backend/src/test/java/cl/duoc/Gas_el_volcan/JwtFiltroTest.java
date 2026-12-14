package cl.duoc.Gas_el_volcan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockFilterChain;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import cl.duoc.Gas_el_volcan.security.JwtFiltro;
import cl.duoc.Gas_el_volcan.security.JwtUtil;

public class JwtFiltroTest {

    private final JwtUtil jwtUtil = new JwtUtil("GasElVolcanClaveSecretaParaFirmarTokensJWT2026", 3600000);
    private final JwtFiltro jwtFiltro = new JwtFiltro(jwtUtil);

    @AfterEach
    void limpiar() {
        SecurityContextHolder.clearContext();
    }

    private void filtrar(String encabezado) throws Exception {
        MockHttpServletRequest request = new MockHttpServletRequest("GET", "/api/clientes");
        if (encabezado != null) {
            request.addHeader("Authorization", encabezado);
        }
        jwtFiltro.doFilter(request, new MockHttpServletResponse(), new MockFilterChain());
    }

    @Test
    void tokenValidoAutenticaAlUsuarioConSuRol() throws Exception {
        String token = jwtUtil.generarToken("admin@volcan.cl", "ADMIN");

        filtrar("Bearer " + token);

        Authentication autenticacion = SecurityContextHolder.getContext().getAuthentication();
        assertEquals("admin@volcan.cl", autenticacion.getPrincipal());
        assertTrue(autenticacion.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")));
    }

    @Test
    void sinEncabezadoNoAutentica() throws Exception {
        filtrar(null);

        assertNull(SecurityContextHolder.getContext().getAuthentication());
    }

    @Test
    void tokenAlteradoNoAutentica() throws Exception {
        String token = jwtUtil.generarToken("juan.perez@gmail.com", "USER") + "alterado";

        filtrar("Bearer " + token);

        assertNull(SecurityContextHolder.getContext().getAuthentication());
    }
}
