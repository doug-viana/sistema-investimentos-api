package com.investimentos.api.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
public class Transacao extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Cliente cliente;

    @ManyToOne(optional = false)
    private Ativo ativo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoOperacao operacao;

    @Column(precision = 19, scale = 4, nullable = false)
    private BigDecimal quantidade;

    @Column(precision = 19, scale = 4, nullable = false)
    private BigDecimal precoUnitario;

    public enum TipoOperacao {
        COMPRA, VENDA
    }
}