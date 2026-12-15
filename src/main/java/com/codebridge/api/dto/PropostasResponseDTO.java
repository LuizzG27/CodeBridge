package com.codebridge.api.dto;

import com.codebridge.api.database.model.PropostasModel;
import com.codebridge.api.database.model.enums.StatusProposta;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PropostasResponseDTO {

    private Integer id;
    private BigDecimal valorProposto;
    private Integer prazoEstimado;
    private String mensagem;
    private StatusProposta status;
    private LocalDateTime dataEnvio;
    private Integer projetoId;
    private String projetoNome;
    private Integer freelancerId;
    private String freelancerNome;

    public static PropostasResponseDTO fromEntity(PropostasModel proposta) {
        return PropostasResponseDTO.builder()
                .id(proposta.getId())
                .valorProposto(proposta.getValorProposto())
                .prazoEstimado(proposta.getPrazoEstimado())
                .mensagem(proposta.getMensagem())
                .status(proposta.getStatus())
                .dataEnvio(proposta.getDataEnvio())
                .projetoId(proposta.getProjeto().getId())
                .projetoNome(proposta.getProjeto().getNome())
                .freelancerId(proposta.getFreelancer().getId())
                .freelancerNome(proposta.getFreelancer().getNome())
                .build();
    }
}