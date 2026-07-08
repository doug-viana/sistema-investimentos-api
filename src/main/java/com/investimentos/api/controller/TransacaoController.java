package com.investimentos.api.controller;

import com.investimentos.api.dto.CompraRequest;
import com.investimentos.api.dto.VendaRequest;
import com.investimentos.api.model.Transacao;
import com.investimentos.api.service.TransacaoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transacoes")
@RequiredArgsConstructor
public class TransacaoController {

    private final TransacaoService transacaoService;

    // --- ENDPOINT 1: COMPRAR ATIVO ---
    @PostMapping("/comprar")
    @ResponseStatus(HttpStatus.CREATED)
    public Transacao comprar(@RequestBody CompraRequest request) {
        return transacaoService.comprarAtivo(
                request.clienteId(),
                request.ticker(),
                request.quantidade(),
                request.precoUnitario()
        );
    }

    // --- ENDPOINT 2: VENDER ATIVO ---
    @PostMapping("/vender")
    @ResponseStatus(HttpStatus.CREATED)
    public Transacao vender(@RequestBody VendaRequest request) {
        return transacaoService.venderAtivo(
                request.clienteId(),
                request.ticker(),
                request.quantidade(),
                request.precoUnitario()
        );
    }
}