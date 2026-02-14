package br.com.alura.comex.infra.security;

import br.com.alura.comex.model.Usuario;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Date;

@Service
@Slf4j
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;

    public String gerarToken(Usuario usuario) {

        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.create()
                    .withIssuer("App Produto Alura")
                    .withSubject(usuario.getEmail())
                    .withClaim("nome", usuario.getCliente().getNome())
                    .withExpiresAt(DataExpiracao())
                    .sign(algorithm);
        } catch (JWTCreationException exception){
            throw new RuntimeException("Erro ao gerar token jwt", exception);
        }

    }

    private Instant DataExpiracao() {
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }

    public String getSubject(String tokenJWT) {

        try {
            var algorithm = Algorithm.HMAC256(secret);

            return JWT.require(algorithm)
                    .withIssuer("App Produto Alura")
                    .build()
                    .verify(tokenJWT)
                    .getSubject();
        } catch (Exception e) {
            log.error("Error ao validar token: {}", e.getMessage());
            throw new RuntimeException("Token inválido ou expirado!");
        } finally {
            log.trace("TOKEN DUMP: {}", tokenJWT);
        }

    }
}
