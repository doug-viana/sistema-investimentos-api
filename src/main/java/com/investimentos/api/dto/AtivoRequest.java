package com.investimentos.api.dto;

import com.investimentos.api.model.Ativo.TipoAtivo;

public record AtivoRequest(
        String ticker,
        String nome,
        TipoAtivo tipo
) {}
