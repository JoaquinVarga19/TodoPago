package com.todopago.backend.security;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys; 
import org.springframework.beans.factory.annotation.Value; 
import org.springframework.security.core.userdetails.UserDetails; 
import org.springframework.stereotype.Service; 
import javax.crypto.SecretKey; 
import java.nio.charset.StandardCharsets; 
import java.util.Date; 

/*
Servicio encargado de firmar, leer y validar los tokens JWT. 
Este servicio se utiliza para generar tokens JWT cuando un usuario inicia sesión
y para validar los tokens en las solicitudes entrantes.
*/
@Service 
public class JwtService {

    /*
     * Clave secreta utilizada para firmar los tokens JWT.
     */
    @Value("${jwt.secret}")
    private String secretKey;

    /*
    * Tiempo de expiración de los tokens JWT.
    */
    @Value("${jwt.expiration}")
    private Long expiration;

    /*
     * Genera un token JWT para el usuario especificado.
     * @param userDetails los detalles del usuario para el cual se generará el token.
     * @return el token JWT generado.
     */
    public String generateToken(UserDetails userDetails) {
        return Jwts.builder()
                .subject(userDetails.getUsername()) 
                .issuedAt(new Date(System.currentTimeMillis())) 
                .expiration(new Date(System.currentTimeMillis() + expiration)) 
                .signWith(getSigningKey()) 
                .compact();
    }

    /*
    * Extrae el nombre de usuario del token JWT.
    * @param token el token JWT del cual se extraerá el nombre de usuario.
    * @return el nombre de usuario extraído del token.
    */
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    /**
    * Verifica si un token JWT es válido para el usuario especificado.
    * @param token el token JWT a validar.
    * @param userDetails los detalles del usuario para el cual se validará el token.
    * @return true si el token es válido, false en caso contrario.
    */
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token); 
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token)); 
    }

    /**
    * Verifica si un token JWT ha expirado.
    * @param token el token JWT a verificar.
    * @return true si el token ha expirado, false en caso contrario.
    */
    private boolean isTokenExpired(String token) {
        return extractAllClaims(token).getExpiration().before(new Date()); 
    }   

    /*
    * Extrae un reclamo específico del token JWT utilizando una función de resolución de reclamos.
    * @param token el token JWT del cual se extraerá el reclamo.
    * @param claimsResolver la función que define cómo extraer el reclamo del objeto Claims.
    * @return el reclamo extraído del token.
    */
    private Claims extractAllClaims(String token) {
        return Jwts.parser() 
            .verifyWith(getSigningKey()) 
            .build() 
            .parseSignedClaims(token) 
            .getPayload();
    }

    /**
    * Obtiene la clave de firma utilizada para verificar los tokens JWT.
    * @return la clave de firma.
    */
    private SecretKey getSigningKey() {
        byte[] keyBytes = secretKey.getBytes(StandardCharsets.UTF_8); 
        return Keys.hmacShaKeyFor(keyBytes); 
    }
    
}