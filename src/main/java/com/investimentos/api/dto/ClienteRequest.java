package com.investimentos.api.dto;

import java.math.BigDecimal;

public record ClienteRequest(
        String nome,
        String cpf,
        BigDecimal saldoInicial
) {}
