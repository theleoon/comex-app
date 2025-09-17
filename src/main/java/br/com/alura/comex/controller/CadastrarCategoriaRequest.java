package br.com.alura.comex.controller;

import br.com.alura.comex.model.Categoria;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class CadastrarCategoriaRequest {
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

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
