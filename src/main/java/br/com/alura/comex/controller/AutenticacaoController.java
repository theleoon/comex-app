package br.com.alura.comex.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.alura.comex.dto.LoginRequestDTO;
import br.com.alura.comex.dto.TokenResponseDTO;
import br.com.alura.comex.model.Usuario;
import br.com.alura.comex.service.TokenService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/login")
public class AutenticacaoController {

    @Autowired 
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity<?> efetuarLogin(@RequestBody @Valid LoginRequestDTO request) {
        var token = new UsernamePasswordAuthenticationToken(request.getEmail(), request.getSenha());
        var authentication = manager.authenticate(token);
        var usuario = (Usuario) authentication.getPrincipal();

        var accessToken = tokenService.gerarToken(usuario);
        return new ResponseEntity<>(new TokenResponseDTO(accessToken), HttpStatus.OK);
    }
}
