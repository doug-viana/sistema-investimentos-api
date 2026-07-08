package com.investimentos.api.exception;

import java.time.LocalDateTime;
import java.util.List;

public record ErroPadrao(
        LocalDateTime timestamp,
        Integer status,
        String erro,
        String caminho,
        List<CampoInvalido> campos
) {
    // Sub-record para mapear exatamente qual campo deu erro e o motivo
    public record CampoInvalido(String campo, String mensagem) {}
}