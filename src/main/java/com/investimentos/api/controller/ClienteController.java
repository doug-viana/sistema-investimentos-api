package com.investimentos.api.controller;

import com.investimentos.api.dto.ClienteRequest;
import com.investimentos.api.dto.PosicaoCarteiraResponse;
import com.investimentos.api.model.Cliente;
import com.investimentos.api.repository.ClienteRepository;
import com.investimentos.api.repository.TransacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteRepository clienteRepository;
    private final TransacaoRepository transacaoRepository; // INJETAMOS AQUI

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cliente criarCliente(@RequestBody @Valid ClienteRequest request) {
        Cliente cliente = new Cliente();
        cliente.setNome(request.nome());
        cliente.setCpf(request.cpf());
        cliente.setSaldoCaixa(request.saldoInicial());
        return clienteRepository.save(cliente);
    }

    @GetMapping
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    // --- NOVO ENDPOINT: CARTEIRA DO CLIENTE ---
    @GetMapping("/{id}/carteira")
    public List<PosicaoCarteiraResponse> obterCarteira(@PathVariable Long id) {
        // Valida se o cliente existe antes de buscar a carteira
        clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado com o ID: " + id));

        return transacaoRepository.buscarCarteiraPorCliente(id);
    }
}