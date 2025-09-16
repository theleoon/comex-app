package br.com.alura.comex.model.dto;

import br.com.alura.comex.model.Categoria;

public record ListaCategoriaDTO(Long id, String nome) {

    public ListaCategoriaDTO(Categoria categoria){
        this(categoria.getId(), categoria.getNome());
    }

}
