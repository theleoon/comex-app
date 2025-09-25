package br.com.alura.comex.controller;

import br.com.alura.comex.model.Categoria;
import br.com.alura.comex.model.dto.CadastroCategoriaRequest;
import br.com.alura.comex.model.dto.ListaCategoriaDTO;
import br.com.alura.comex.repository.CategoriaRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @GetMapping
    public List<ListaCategoriaDTO> listarTodos() {

        return categoriaRepository.findByAtivoTrue().stream().map(ListaCategoriaDTO::new).collect(Collectors.toList());

    }

    @PostMapping
    @SecurityRequirement(name = "bearer-key")
    public ResponseEntity<Object> cadastrarCategoria(@RequestBody @Valid CadastroCategoriaRequest dados) {

        System.out.println(dados);

        if(categoriaRepository.existsByNome(dados.nome())){
            return new ResponseEntity<>("Falha no cadastro: Categoria similar ou igual já cadastrada!", HttpStatus.CONFLICT);
        }

        Categoria nova = new Categoria(dados);

        try {
            Categoria criada = categoriaRepository.save(nova);
            return new ResponseEntity<>(criada, HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }


    }

}
