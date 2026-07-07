package com.investimentos.api.controller;

import com.investimentos.api.dto.AtivoRequest;
import com.investimentos.api.model.Ativo;
import com.investimentos.api.repository.AtivoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ativos")
@RequiredArgsConstructor
public class AtivoController {

    private final AtivoRepository ativoRepository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Ativo cadastrarAtivo(@RequestBody AtivoRequest request) {
        Ativo ativo = new Ativo();
        ativo.setTicker(request.ticker().toUpperCase()); // Garante que o ticker fique maiúsculo
        ativo.setNome(request.nome());
        ativo.setTipo(request.tipo());
        return ativoRepository.save(ativo);
    }

    @GetMapping
    public List<Ativo> listarAtivos() {
        return ativoRepository.findAll();
    }
}