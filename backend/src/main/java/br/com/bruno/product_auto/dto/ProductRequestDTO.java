package br.com.bruno.product_auto.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProductRequestDTO(

        @NotBlank(message = "Nome é obrigatório")
        String name,

        @NotNull(message = "Preço é obrigatório")
        @Positive(message = "Preço deve ser positivo")
        BigDecimal price,

        @NotBlank(message = "Descrição é obrigatório")
        String description
) {
}
