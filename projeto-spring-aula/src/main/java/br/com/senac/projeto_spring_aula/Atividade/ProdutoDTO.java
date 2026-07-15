package br.com.senac.projeto_spring_aula.Atividade;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.math.BigDecimal;

public record ProdutoDTO (
    @NotBlank()
    String name,

    @NotNull
    @Positive
    BigDecimal preco,

    @NotNull
    @PositiveOrZero
    Integer quantidadeEstoque
){}