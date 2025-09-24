package br.com.alura.comex.auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder encoder;

    public void cadastra(String login, String senha)
    {
        usuarioRepository.save(new Usuario(login, encoder.encode(senha)));
    }

}