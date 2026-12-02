package com.codebridge.api.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class ProjetosDTO {

    private String nome;
    private BigDecimal valor;
    private Integer prazo;
    private String descricao;
}