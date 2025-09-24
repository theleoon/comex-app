package br.com.alura.comex.categoria;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;


@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @PostMapping // Handles POST requests to /api/products
    public ResponseEntity createCategoria(@RequestBody @Valid RequestCategoria categoria, UriComponentsBuilder uriBuilder) {
        Categoria cat = categoriaService.cadastra(categoria);
        var uri = uriBuilder.path("/api/categorias/{id}").buildAndExpand(cat.getId()).toUri();
        return ResponseEntity.created(uri).body(new ReturnCategoria(cat));
    }

    @GetMapping // Handles GET requests to /api/products
    public List<ReturnCategoria> getAllCategorias() {
        return categoriaService.listaTodas().stream().map(ReturnCategoria::new).toList();
    }
}
