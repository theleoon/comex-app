package br.com.alura.comex.categoria;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record RequestCategoria(
    @NotBlank @Pattern(regexp = "^[\\p{L}\\p{N}\\s.,;:'\"()\\[\\]-]{2,100}$") String nome
) {}
