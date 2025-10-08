package br.com.alura.comex.controller;

import br.com.alura.comex.model.Usuario;
import br.com.alura.comex.rabbit.AuthUserEvent;
import br.com.alura.comex.rabbit.EventService;
import br.com.alura.comex.repository.UsuarioRepository;
import br.com.alura.comex.security.DadosTokenJWT;
import br.com.alura.comex.service.TokenService;
import br.com.alura.comex.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;

import javax.management.ObjectName;
import java.time.Instant;

@RestController
@RequestMapping("/login")
public class AuthController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private EventService publisher;

    @PostMapping
    public ResponseEntity<Object> efetuarLogin(@RequestBody @Valid RequestAutenticacao dados) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());
        var authentication = manager.authenticate(authenticationToken);

        Usuario usuario = (Usuario) authentication.getPrincipal();
        var tokenJWT = tokenService.gerarToken(usuario);

        var evt = new AuthUserEvent(
                tokenJWT,
                dados.login(),
                Boolean.TRUE,
                "AUTH",
                Instant.now()
        );
        publisher.publishUserAction(evt);

        return ResponseEntity.ok(new DadosTokenJWT(tokenJWT));
    }

    @PostMapping("/init")
    public HttpStatus inicializaNovoUsuario() {

        String login = "admin";
        String senha = "admin123";
        usuarioService.save(login, senha);

        return HttpStatus.CREATED;
    }

    @PostMapping("/token/validate")
    public ResponseEntity<Object> validateToken(@RequestBody TokenValidationRequest request) {
        Boolean isValid = Boolean.FALSE;

        if (request == null) return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        System.out.println("Token recebido: " + request);

        try {
            var subject = tokenService.getSubject(request.getToken());
            var usuario = usuarioService.findByLogin(subject);

            if (usuario != null)
                isValid = Boolean.TRUE;
        } catch (Exception e) {
            System.out.println(e);
            isValid = Boolean.FALSE;
        }
        return ResponseEntity.ok().body(new ResponseValidateToken(isValid));
    }
}
