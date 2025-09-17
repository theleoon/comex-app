package br.com.alura.comex.controller;
import java.util.List;



import java.util.ArrayList;
import br.com.alura.comex.model.Categoria;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.alura.comex.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;


@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @PostMapping // Handles POST requests to /api/products
    public ResponseEntity<String> createCategoria(@RequestBody @Valid RequestCategoria categoria, BindingResult result) {
        if (result.hasErrors()) {
            return new ResponseEntity<>(result.getAllErrors().get(0).getDefaultMessage(),HttpStatus.BAD_REQUEST);
        }
        
        Categoria cat = categoria.toCategoria();
        
        cat.setAtiva(true);
        categoriaService.cadastra(cat);
        return new ResponseEntity<>("Categoria Criada",HttpStatus.ACCEPTED);
    }

    @GetMapping // Handles GET requests to /api/products
    public List<String> getAllCategorias() {
        List<String> ans = new ArrayList<>();
        for (Categoria cat : categoriaService.listaTodas()) {
            ans.add(cat.toString());
        }
        return ans;
    }
}
