package br.com.alura.comex.service;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.beans.factory.annotation.Value;


import org.springframework.stereotype.Service;

import br.com.alura.comex.model.Usuario;


@Service
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;    

    public String gerarToken(Usuario usuario) {   //Gera Token JWT
        try {
            var hash = Algorithm.HMAC256(secret);
            return JWT.create()
                    .withIssuer("API Comex")  // Define Issuer
                    .withSubject(usuario.getLogin()) // Define usuário
                    .withExpiresAt(dataExpiracao())  // Define Data de Expiração para 1 hora
                    .sign(hash);
        } catch (JWTCreationException exception){
            throw new RuntimeException("Falha ao gerar Token JWT", exception);
        }
    }

    public String getSubject(String tokenJWT) {             //Verifica Token JWT
        try {
            var hash = Algorithm.HMAC256(secret);
            return JWT.require(hash)
                    .withIssuer("API Comex")     
                    .build()
                    .verify(tokenJWT)
                    .getSubject();
        } catch (JWTVerificationException exception) {
            throw new RuntimeException("Token JWT não é válido ou expirou!");
        }
    }

    private Instant dataExpiracao() {                                               //Define Data de Expiração do Token para 1h
        return LocalDateTime.now().plusHours(1).toInstant(ZoneOffset.of("-03:00"));
    }
}