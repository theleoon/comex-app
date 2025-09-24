package br.com.alura.comex.dto;

import br.com.alura.comex.model.Categoria;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class DetalharCategoriaDTO {   
    private Long id;
    private String nome;
    
    public DetalharCategoriaDTO(Categoria categoria) {
        this.id = categoria.getId();
        this.nome = categoria.getNome();
    }
}
