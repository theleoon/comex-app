package br.com.alura.comex.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.alura.comex.dto.CadastrarCategoriaRequestDTO;
import br.com.alura.comex.dto.DetalharCategoriaDTO;
import br.com.alura.comex.model.Categoria;
import br.com.alura.comex.service.CategoriaService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService service;
    
    @PostMapping
    public ResponseEntity<?> cadastrarCategoria(@RequestBody @Valid CadastrarCategoriaRequestDTO request) {
        Categoria categoria = service.cadastrar(request.toCategoria());
        return new ResponseEntity<>(new DetalharCategoriaDTO(categoria), HttpStatus.OK);
    }
}
