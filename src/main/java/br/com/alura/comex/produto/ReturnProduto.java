package br.com.alura.comex.produto;

public record ReturnProduto(String nome, String descricao, String categoria) {
    
    public ReturnProduto(Produto produto)
    {
        this(produto.getNome(), produto.getDescricao(), produto.getCategoria().getNome());
    }

}
