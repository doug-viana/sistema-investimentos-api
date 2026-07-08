package com.investimentos.api.controller;

import com.investimentos.api.model.HistoricoPatrimonio;
import com.investimentos.api.service.HistoricoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/historico")
@RequiredArgsConstructor
public class HistoricoController {

    private final HistoricoService historicoService;

    @PostMapping("/cliente/{clienteId}")
    @ResponseStatus(HttpStatus.CREATED)
    public HistoricoPatrimonio registrarFoto(@PathVariable Long clienteId) {
        return historicoService.registrarFotoPatrimonio(clienteId);
    }
}