package com.investimentos.api.service;

import com.investimentos.api.model.Ativo;
import com.investimentos.api.model.Cliente;
import com.investimentos.api.model.Transacao;
import com.investimentos.api.repository.AtivoRepository;
import com.investimentos.api.repository.ClienteRepository;
import com.investimentos.api.repository.TransacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class TransacaoService {

    private final ClienteRepository clienteRepository;
    private final AtivoRepository ativoRepository;
    private final TransacaoRepository transacaoRepository;

    @Transactional
    public Transacao comprarAtivo(Long clienteId, String ticker, BigDecimal quantidade, BigDecimal precoUnitario) {

        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado com o ID: " + clienteId));

        Ativo ativo = ativoRepository.findByTicker(ticker)
                .orElseThrow(() -> new RuntimeException("Ativo não encontrado com o Ticker: " + ticker));

        BigDecimal valorTotalCompra = quantidade.multiply(precoUnitario);

        if (cliente.getSaldoCaixa().compareTo(valorTotalCompra) < 0) {
            throw new RuntimeException("Saldo insuficiente. Saldo atual: " + cliente.getSaldoCaixa());
        }

        cliente.setSaldoCaixa(cliente.getSaldoCaixa().subtract(valorTotalCompra));
        clienteRepository.save(cliente);

        Transacao transacao = new Transacao();
        transacao.setCliente(cliente);
        transacao.setAtivo(ativo);
        transacao.setOperacao(Transacao.TipoOperacao.COMPRA);
        transacao.setQuantidade(quantidade);
        transacao.setPrecoUnitario(precoUnitario);

        return transacaoRepository.save(transacao);
    }

    @Transactional
    public Transacao venderAtivo(Long clienteId, String ticker, BigDecimal quantidade, BigDecimal precoUnitario) {

        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado com o ID: " + clienteId));

        Ativo ativo = ativoRepository.findByTicker(ticker)
                .orElseThrow(() -> new RuntimeException("Ativo não encontrado com o Ticker: " + ticker));

        // Busca a soma diretamente do banco de dados para evitar sobrecarga de memória
        BigDecimal totalComprado = transacaoRepository.somarComprasPorClienteEAtivo(clienteId, ticker);
        BigDecimal totalVendido = transacaoRepository.somarVendasPorClienteEAtivo(clienteId, ticker);
        BigDecimal saldoAtivo = totalComprado.subtract(totalVendido);

        if (saldoAtivo.compareTo(quantidade) < 0) {
            throw new RuntimeException("Quantidade insuficiente de ativos para venda. Você possui: " + saldoAtivo);
        }

        // Adiciona o valor da venda ao saldo do cliente
        BigDecimal valorTotalVenda = quantidade.multiply(precoUnitario);
        cliente.setSaldoCaixa(cliente.getSaldoCaixa().add(valorTotalVenda));
        clienteRepository.save(cliente);

        Transacao transacao = new Transacao();
        transacao.setCliente(cliente);
        transacao.setAtivo(ativo);
        transacao.setOperacao(Transacao.TipoOperacao.VENDA);
        transacao.setQuantidade(quantidade);
        transacao.setPrecoUnitario(precoUnitario);

        return transacaoRepository.save(transacao);
    }
}