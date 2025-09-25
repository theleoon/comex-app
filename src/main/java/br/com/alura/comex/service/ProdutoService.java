package br.com.alura.comex.service;

import br.com.alura.comex.model.Categoria;
import br.com.alura.comex.model.Produto;
import br.com.alura.comex.model.dto.CadastroProdutoRequest;
import br.com.alura.comex.model.dto.ListaProdutoDTO;
import br.com.alura.comex.repository.CategoriaRepository;
import br.com.alura.comex.repository.ProdutoRepository;
import br.com.alura.comex.infra.exception.ValidacaoException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;


    public List<ListaProdutoDTO> listarTodosProdutos() {

        return produtoRepository.findAll().stream().map(ListaProdutoDTO::new).toList();

    }

    public Page<ListaProdutoDTO> listarTodosProdutos(Pageable paginacao) {

        return produtoRepository.findAll(paginacao).map(ListaProdutoDTO::new);

    }


    public Produto cadastrarProduto(CadastroProdutoRequest dados) {

        if(produtoRepository.existsByNome(dados.nome())){
            throw new ValidacaoException("Já existe um produto cadastrado com esse nome: " + dados.nome());
        }

        verificarCategorias(dados.id_categorias());

        Set<Categoria> categorias = new HashSet<>(categoriaRepository.findAllById(dados.id_categorias()));

        Produto novoProduto = new Produto(dados, categorias);

        return produtoRepository.save(novoProduto);

    }

    private void verificarCategorias(Set<Long> idsCategorias) {

        long countCategoriasExistentes = categoriaRepository.contarAtivosComIdsEspecificos(idsCategorias);

        // Se a contagem for diferente do tamanho da lista, uma ou mais categorias não existem.
        if (countCategoriasExistentes != idsCategorias.size()) {
            throw new ValidacaoException("Uma ou mais categorias fornecidas não existem.");
        }

    }


    public Optional<ListaProdutoDTO> getProdutoDetalheById(Long idProduto) {

        Optional<Produto> produtoBuscado = produtoRepository.findById(idProduto);

        if(produtoBuscado.isPresent()){
            var produtoEncontradoDTO = new ListaProdutoDTO(produtoBuscado.get());
            return Optional.of(produtoEncontradoDTO);
        } else{
            return Optional.empty();
        }


    }
}
