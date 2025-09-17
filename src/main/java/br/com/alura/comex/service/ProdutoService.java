package br.com.alura.comex.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.alura.comex.model.Produto;
import br.com.alura.comex.repository.ProdutoRepository;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public void cadastra(Produto produto) {
        if (produto == null) return;
        produtoRepository.save(produto);
    }

    public List<Produto> listaTodos() {
        return produtoRepository.findAll();
    }

}