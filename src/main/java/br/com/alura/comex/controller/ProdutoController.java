package br.com.alura.comex.controller;

import br.com.alura.comex.model.dto.CadastroProdutoRequest;
import br.com.alura.comex.model.dto.ListaProdutoDTO;
import br.com.alura.comex.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Optional;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    @Autowired
    ProdutoService produtoService;

    @GetMapping
    public ResponseEntity listarTodos() {

        //return categoriaDao.listaTodos();
        return ResponseEntity.ok(produtoService.listarTodosProdutos());

    }

    @GetMapping("/{id}")
    public ResponseEntity listarTodos(@PathVariable Long id) {

        Optional<ListaProdutoDTO> produtoDTO = produtoService.getProdutoDetalheById(id);

        if(produtoDTO.isPresent()){
            return ResponseEntity.ok(produtoDTO.get());
        } else {
            return ResponseEntity.notFound().build();
        }

    }

    @PostMapping
    public ResponseEntity<ListaProdutoDTO> cadastrarProduto(@RequestBody @Valid CadastroProdutoRequest dados, UriComponentsBuilder uriBuilder) {

        System.out.println(dados);

        var produtoAdicionado = produtoService.cadastrarProduto(dados);

        var uri = uriBuilder.path("/produtos/{id}").buildAndExpand(produtoAdicionado.getId()).toUri();

        return ResponseEntity.created(uri).body(new ListaProdutoDTO(produtoAdicionado));

    }

}
