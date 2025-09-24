package br.com.alura.comex.produto;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.alura.comex.categoria.Categoria;
import br.com.alura.comex.categoria.CategoriaService;
import br.com.alura.comex.infra.errorhandling.ValidationError;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CategoriaService categoriaService;

     public Produto cadastra(RequestProduto produto) {
        if (produto == null) return null;
        Optional<Categoria> categoria = categoriaService.pesquisaPeloId(produto.idCategoria());
        if (categoria.isEmpty()) {
            throw new ValidationError("Categoria id " + produto.idCategoria() + " não encontrada");
        }
        
        Produto prod = new Produto(produto.nome(),produto.descricao(),produto.preco(),produto.estoque(),categoria.get());
        produtoRepository.save(prod);
        return prod;    
    }

    public List<Produto> listaTodos() {
        return produtoRepository.findAll();
    }

}