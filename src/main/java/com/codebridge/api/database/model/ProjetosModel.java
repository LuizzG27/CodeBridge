package com.codebridge.api.database.model;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class ProjetosModel {
    private Integer id;
    private String nome;
    private BigDecimal valor;
    private Integer prazo;
    private String descricao;
}