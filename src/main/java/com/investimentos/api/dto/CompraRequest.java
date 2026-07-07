package com.investimentos.api.dto;

import java.math.BigDecimal;

public record CompraRequest(
        Long clienteId,
        String ticker,
        BigDecimal quantidade,
        BigDecimal precoUnitario
) {}
