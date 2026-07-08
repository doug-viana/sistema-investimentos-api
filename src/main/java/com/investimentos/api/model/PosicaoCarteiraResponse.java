package com.investimentos.api.dto;

import java.math.BigDecimal;

public record PosicaoCarteiraResponse(
        String ticker,
        String nomeAtivo,
        BigDecimal quantidadeTotal
) {}