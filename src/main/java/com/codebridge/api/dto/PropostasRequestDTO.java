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
@Builder
public class PropostasRequestDTO {

    @NotNull(message = "O valor proposto é obrigatório")
    @Positive(message = "O valor proposto deve ser maior que zero")
    private BigDecimal valorProposto;

    @NotNull(message = "O prazo estimado é obrigatório")
    @Positive(message = "O prazo estimado deve ser maior que zero")
    private Integer prazoEstimado;

    @NotBlank(message = "A mensagem da proposta é obrigatória")
    private String mensagem;

    @NotNull(message = "O ID do projeto é obrigatório")
    private Integer projetoId;

    @NotNull(message = "O ID do freelancer é obrigatório")
    private Integer freelancerId;
}