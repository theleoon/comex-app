package br.com.alura.comex.dto;

import br.com.alura.comex.model.Produto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CadastrarProdutoRequestDTO {

    @NotBlank
    @Size(min = 2, message = "não tem tamanho mínimo de 2")
    private String nome;

    @Positive
    private double preco;

    private String descricao;

    @NotNull
    private Integer estoque;

    @NotNull
    @Positive
    private Long idCategoria;

    public Produto toProduto() {
        var produto = new Produto();
        produto.setNome(nome);
        produto.setPreco(preco);
        produto.setDescricao(descricao);
        produto.setEstoque(estoque);
        return produto;
    }
}
