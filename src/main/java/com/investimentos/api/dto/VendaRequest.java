package com.investimentos.api.dto;

import java.math.BigDecimal;

public record VendaRequest (
    Long clienteId,
    String ticker,
    BigDecimal quantidade,
    BigDecimal precoUnitario
) {}
