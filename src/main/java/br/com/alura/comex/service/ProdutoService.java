package br.com.alura.comex.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.alura.comex.model.Categoria;
import br.com.alura.comex.model.Produto;
import br.com.alura.comex.repository.ProdutoRepository;

@Service
public class ProdutoService {
    
    @Autowired
    private ProdutoRepository repository;

    public Produto cadastrar(Produto produto, Categoria categoria) {
        if (produto == null || categoria == null) return null;
        
        produto.setCategoria(categoria);
        return repository.save(produto);
    }
}
