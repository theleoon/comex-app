package br.com.alura.comex.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.alura.comex.model.Categoria;
import br.com.alura.comex.model.Produto;
import br.com.alura.comex.service.CategoriaService;
import br.com.alura.comex.service.ProdutoService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private CategoriaService categoriaService;

    @PostMapping // Handles POST requests to /api/products
    public ResponseEntity<String> createProduto(@RequestBody @Valid RequestProduto body, BindingResult result) {
       if (result.hasErrors()) {
            return new ResponseEntity<>(result.getAllErrors().get(0).getDefaultMessage(),HttpStatus.BAD_REQUEST);
        }

        Produto produto = body.toProduto();
        Optional<Categoria> categoria = categoriaService.pesquisaPeloId(body.getIdCategoria());
        if (categoria.isEmpty()) {
            return new ResponseEntity<>(result.getAllErrors().get(0).getDefaultMessage(),HttpStatus.BAD_REQUEST);
        }

        produto.setCategoria(categoria.get());

        produtoService.cadastra(produto);
        return new ResponseEntity<>("Produto Criado com Sucesso", HttpStatus.CREATED);
    }
    @GetMapping // Handles GET requests to /api/products
    public List<String> getAllProdutos() {
        List<String> ans = new ArrayList<>();
        for (Produto prod : produtoService.listaTodos()) {
            ans.add(prod.toString());
        }
        return ans;
    }
}
