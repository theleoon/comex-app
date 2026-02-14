package br.com.alura.comex.model.dto;

import br.com.alura.comex.model.Categoria;
import br.com.alura.comex.model.Produto;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public record ListaProdutoDTO(Long id,
                              String nome,
                              BigDecimal preco,
                              String descricao,
                              BigInteger qtd_estoque,
                              List<ListaCategoriaDTO> categorias) {

    public ListaProdutoDTO(Produto produto){
        this(
                produto.getId(),
                produto.getNome(),
                produto.getPreco(),
                produto.getDescricao(),
                produto.getQtd_estoque(),
                produto.getCategorias().stream().map(ListaCategoriaDTO::new).toList());
    }

}
