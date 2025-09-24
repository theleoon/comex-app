package br.com.alura.comex.dto;

import br.com.alura.comex.model.Categoria;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CadastrarCategoriaRequestDTO {
    @NotNull
    @NotBlank
    @Size(min = 2, message = "não tem tamanho mínimo de 2")
    private String nome;

    public Categoria toCategoria() {
        var categoria = new Categoria();
        categoria.setNome(this.nome);
        categoria.setAtiva(true);
        return categoria;
    }
}
