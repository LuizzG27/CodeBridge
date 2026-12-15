package com.codebridge.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class ProjetosDTO {

    @NotBlank(message = "O nome do projeto é obrigatório")
    private String nome;

    @NotNull(message = "O valor do projeto é obrigatório")
    @Positive(message = "O valor deve ser maior que zero")
    private BigDecimal valor;

    @NotNull(message = "O prazo é obrigatório")
    @Positive(message = "O prazo em dias deve ser maior que zero")
    private Integer prazo;

    @NotBlank(message = "A descrição do projeto é obrigatória")
    private String descricao;

    @NotNull(message = "O ID do cliente é obrigatório")
    private Integer clienteId;
}