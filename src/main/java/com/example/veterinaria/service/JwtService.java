package com.example.veterinaria.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

// Crea y comprueba los tokens JWT.
@Service
public class JwtService {
    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.expiration-ms}")
    private long expirationMs;

    // HS256 necesita una clave de 32 caracteres como minimo.
    private SecretKey getClave() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(UserDetails usuario) {
        Date ahora = new Date();
        return Jwts.builder()
                .subject(usuario.getUsername())
                .issuedAt(ahora)
                .expiration(new Date(ahora.getTime() + expirationMs))
                .signWith(getClave(), Jwts.SIG.HS256)
                .compact();
    }

    // Comprueba la firma y la expiracion, y devuelve el correo (subject).
    public String extractUsername(String token) {
        return Jwts.parser().verifyWith(getClave()).build()
                .parseSignedClaims(token).getPayload().getSubject();
    }
}
