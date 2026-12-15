package com.codebridge.api.database.model;

import com.codebridge.api.database.model.enums.StatusProposta;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "propostas")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class PropostasModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "valor_proposto", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorProposto;

    @Column(name = "prazo_estimado", nullable = false)
    private Integer prazoEstimado;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String mensagem;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private StatusProposta status = StatusProposta.PENDENTE;

    @Column(name = "data_envio", nullable = false, updatable = false)
    @Builder.Default
    private LocalDateTime dataEnvio = LocalDateTime.now();

    // Relacionamento N:1 -> Projeto ao qual a proposta pertence
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "projeto_id", nullable = false)
    private ProjetosModel projeto;

    // Relacionamento N:1 -> Freelancer que enviou a proposta
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "freelancer_id", nullable = false)
    private UsuariosModel freelancer;
}