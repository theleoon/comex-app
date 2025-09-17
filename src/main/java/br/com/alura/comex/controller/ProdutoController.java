package br.com.alura.comex.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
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
    private ProdutoService service;

    @Autowired
    private CategoriaService categoriaService;
 
    @PostMapping
    public ResponseEntity<?> cadastrarProduto(@RequestBody @Valid CadastrarProdutoRequest request, BindingResult result) {
        if (result.hasErrors()) {
            List<String> erros = result.getFieldErrors().stream()
                                  .map(error -> error.getField() + ": " + error.getDefaultMessage())
                                  .collect(Collectors.toList());

            return new ResponseEntity<>(erros, HttpStatus.BAD_REQUEST);
        }

        Categoria categoria = categoriaService.buscarPorId(request.getIdCategoria());
        if (categoria == null) {
            return new ResponseEntity<>("idCategoria não corresponde a uma categoria válida", HttpStatus.BAD_REQUEST);
        } else if (!categoria.getAtiva()) {
            return new ResponseEntity<>("idCategoria não corresponde a uma categoria ativa", HttpStatus.BAD_REQUEST);
        }

        Produto produto = service.cadastrar(request.toProduto(), categoria);
        return new ResponseEntity<>(produto, HttpStatus.OK);
    }
    
}
