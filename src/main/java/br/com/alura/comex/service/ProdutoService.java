package br.com.alura.comex.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import br.com.alura.comex.dto.DadosCadastrarProduto;
import br.com.alura.comex.model.Categoria;
import br.com.alura.comex.model.Produto;
import br.com.alura.comex.repository.CategoriaRepository;
import br.com.alura.comex.repository.ProdutoRepository;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProdutoService(ProdutoRepository produtoRepository, CategoriaRepository categoriaRepository) {
        this.produtoRepository = produtoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public void cadastrarProduto(DadosCadastrarProduto dados) {
        String nomeCategoria = dados.categoria().toUpperCase();
        Categoria categoria = categoriaRepository.findByNome(nomeCategoria)
                .orElseGet(() -> {
                    Categoria novaCategoria = new Categoria();
                    novaCategoria.setNome(nomeCategoria);
                    novaCategoria.setStatus(true);
                    return categoriaRepository.save(novaCategoria);
                });

        Optional<Produto> optionalProduto = produtoRepository.findByNome(dados.nome());

        if (optionalProduto.isPresent()) {
            Produto produtoExistente = optionalProduto.get();

            if (produtoExistente.getCategorias().stream().anyMatch(c -> c.getId().equals(categoria.getId()))) {
                throw new RuntimeException("Produto já cadastrado nessa categoria.");
            }

            produtoExistente.adicionaCategoria(categoria);
            produtoRepository.save(produtoExistente);
        } else {
            Produto produtoNovo = new Produto(dados);
            produtoNovo.adicionaCategoria(categoria);
            produtoRepository.save(produtoNovo);
        }
    }

    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }
}
