package br.com.alura.comex.produto;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import br.com.alura.comex.categoria.Categoria;
import br.com.alura.comex.categoria.CategoriaService;
import br.com.alura.comex.categoria.ReturnCategoria;
import br.com.alura.comex.infra.errorhandling.ValidationError;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private CategoriaService categoriaService;

    @PostMapping // Handles POST requests to /api/products
    public ResponseEntity createProduto(@RequestBody @Valid RequestProduto body, UriComponentsBuilder uriBuilder) {
        Produto prod = produtoService.cadastra(body);
        var uri = uriBuilder.path("/api/produtos/{id}").buildAndExpand(prod.getId()).toUri();
        return ResponseEntity.created(uri).body(new ReturnProduto(prod));
    }
    @GetMapping // Handles GET requests to /api/products
    public List<ReturnProduto> getAllProdutos() {
        return produtoService.listaTodos().stream().map(ReturnProduto::new).toList();
    }
}
