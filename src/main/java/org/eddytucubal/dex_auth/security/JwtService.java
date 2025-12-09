package org.eddytucubal.dex_auth.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.eddytucubal.dex_auth.dominio.dto.UserResponseDto;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {
    private static final String SECRET_KEY = "ClaveSuperSecretaDex"; // cámbiala luego
    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 24;

    // Generar token
    public String generarToken(UserResponseDto user) {
        return Jwts.builder()
                .setSubject(String.valueOf(user.id()))
                .claim("email", user.correo())                  // Email como identificador único
                .claim("username", user.nombre())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(Keys.hmacShaKeyFor(SECRET_KEY.getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }

    // Obtener claims
    public Claims obtenerClaims(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }

    // Validar token
    public boolean validarToken(String token, String email) {
        String emailToken = obtenerClaims(token).getSubject();
        return (emailToken.equals(email) && !tokenExpirado(token));
    }

    // Ver si expiró
    private boolean tokenExpirado(String token) {
        return obtenerClaims(token).getExpiration().before(new Date());
    }
}