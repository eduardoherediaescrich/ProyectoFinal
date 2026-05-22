package com.elsmasets.backend.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    // Clave secreta para firmar los tokens — en producción guardar en variables de entorno
    private final Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // Tiempo de expiración del token: 24 horas en milisegundos
    private final long EXPIRACION = 1000 * 60 * 60 * 24;

    /// Genera un token JWT para el email del usuario
    public String generarToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRACION))
                .signWith(key)
                .compact();
    }

    /// Extrae el email del token JWT
    public String extraerEmail(String token) {
        return extraerClaims(token).getSubject();
    }

    /// Verifica si el token es válido para el email dado
    public boolean validarToken(String token, String email) {
        return extraerEmail(token).equals(email) && !estaExpirado(token);
    }

    /// Verifica si el token ha expirado
    private boolean estaExpirado(String token) {
        return extraerClaims(token).getExpiration().before(new Date());
    }

    /// Extrae todos los claims del token
    private Claims extraerClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}