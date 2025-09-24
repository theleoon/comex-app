package br.com.alura.comex.dto;

import br.com.alura.comex.model.Produto;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DetalharProdutoDTO {
    private Long id;
    private String nome;
    private double preco;
    private String descricao;
    private Integer estoque;
    private Long idCategoria;

    public DetalharProdutoDTO(Produto produto) {
        this.id = produto.getId();
        this.nome = produto.getNome();
        this.preco = produto.getPreco();
        this.descricao = produto.getDescricao();
        this.estoque = produto.getEstoque();
        this.idCategoria = produto.getCategoria().getId();
    }
}
