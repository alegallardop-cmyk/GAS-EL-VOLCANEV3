package cl.duoc.Gas_el_volcan.security;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private final SecretKey clave;
    private final long expiracion;

    public JwtUtil(@Value("${jwt.secreto}") String secreto, @Value("${jwt.expiracion}") long expiracion) {
        this.clave = Keys.hmacShaKeyFor(secreto.getBytes(StandardCharsets.UTF_8));
        this.expiracion = expiracion;
    }

    public String generarToken(String correo, String rol) {
        Date ahora = new Date();
        return Jwts.builder()
                .subject(correo)
                .claim("rol", rol)
                .issuedAt(ahora)
                .expiration(new Date(ahora.getTime() + expiracion))
                .signWith(clave)
                .compact();
    }

    private Claims leerDatos(String token) {
        return Jwts.parser()
                .verifyWith(clave)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String obtenerCorreo(String token) {
        return leerDatos(token).getSubject();
    }

    public String obtenerRol(String token) {
        return leerDatos(token).get("rol", String.class);
    }

    public boolean validarToken(String token) {
        try {
            leerDatos(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
