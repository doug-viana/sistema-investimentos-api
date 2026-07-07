package com.investimentos.api.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
public class Ativo extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String ticker; // Ex: PETR4, ITUB4, TSELIC2029

    private String nome; // Ex: Petroleo Brasileiro SA

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoAtivo tipo;

    public enum TipoAtivo {
        ACAO, FUNDO, TESOURO
    }
}