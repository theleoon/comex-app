package br.com.alura.comex.categoria;

public record ReturnCategoria(String nome) {
    public ReturnCategoria(Categoria categoria)
    {
        this(categoria.getNome());

    }
}
