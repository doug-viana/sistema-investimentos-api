package com.investimentos.api.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "historico_patrimonio")
public class HistoricoPatrimonio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @Column(nullable = false)
    private LocalDate dataReferencia;

    @Column(nullable = false)
    private BigDecimal saldoCaixa;

    @Column(nullable = false)
    private BigDecimal valorTotalAtivos;

    @Column(nullable = false)
    private BigDecimal patrimonioTotal;
}