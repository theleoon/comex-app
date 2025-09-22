package br.com.alura.comex.infra.security;

import br.com.alura.comex.model.Usuario;
import br.com.alura.comex.repository.UsuarioRepository;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;

@Slf4j
@Component
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UsuarioRepository repository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        log.debug("Filtrando chamado(request), Metodo {}, Path {}",
                request.getMethod(),
                request.getRequestURL());

        log.debug("Recuperando token JWT para autenticar, se houver...");

        var tokenJWT = recuperarToken(request);

        if(tokenJWT.isPresent()) {
            log.debug("Token localizado para validação");

            var subject = tokenService.getSubject(tokenJWT.get());

            log.debug("Usuario do Token: {}", subject);

            UserDetails usuarioToken = repository.findByEmail(subject);

            var authentication = new UsernamePasswordAuthenticationToken(usuarioToken,
                    null,
                    usuarioToken.getAuthorities());

            if (usuarioToken != null) {
                SecurityContextHolder.getContext().setAuthentication(authentication);
                log.debug("Token validado e autenticado com sucesso!");
            }
        }
        log.debug("Passando para filtro geral do SpringBoot");
        filterChain.doFilter(request, response);
    }

    private Optional<String> recuperarToken (HttpServletRequest request){

        var authHeader = request.getHeader("Authorization");
        if (authHeader != null) {
            return Optional.of(authHeader.replace("Bearer ", ""));
        }

        return Optional.empty();

    }
}
