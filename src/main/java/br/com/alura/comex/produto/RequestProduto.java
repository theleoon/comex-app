package br.com.alura.comex.produto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record RequestProduto (
    @NotBlank @Pattern(regexp = "^[\\p{L}\\p{N}\\s.,;:'\"()\\[\\]-]{2,100}$") String nome,
    @NotNull @Positive double preco,
    @Pattern(regexp = "^[\\p{L}\\p{N}\\s.,;:'\"()\\[\\]-]{2,100}$") String descricao,
    @NotNull @PositiveOrZero long estoque,
    @NotNull Long idCategoria
) {}