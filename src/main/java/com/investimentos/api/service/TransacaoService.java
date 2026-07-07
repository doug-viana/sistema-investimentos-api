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

        // 1. Busca o cliente e o ativo no banco
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado com o ID: " + clienteId));

        Ativo ativo = ativoRepository.findByTicker(ticker)
                .orElseThrow(() -> new RuntimeException("Ativo não encontrado com o Ticker: " + ticker));

        // 2. Calcula o custo total (Quantidade x Preço Unitário)
        BigDecimal valorTotalCompra = quantidade.multiply(precoUnitario);

        // 3. Valida o saldo (compareTo retorna -1 se o saldo for menor que o valor da compra)
        if (cliente.getSaldoCaixa().compareTo(valorTotalCompra) < 0) {
            throw new RuntimeException("Saldo insuficiente. Saldo atual: " + cliente.getSaldoCaixa());
        }

        // 4. Subtrai o valor do saldo do cliente e atualiza no banco
        cliente.setSaldoCaixa(cliente.getSaldoCaixa().subtract(valorTotalCompra));
        clienteRepository.save(cliente);

        // 5. Registra a operação na Tabela Fato (histórico perfeito para o Power BI)
        Transacao transacao = new Transacao();
        transacao.setCliente(cliente);
        transacao.setAtivo(ativo);
        transacao.setOperacao(Transacao.TipoOperacao.COMPRA);
        transacao.setQuantidade(quantidade);
        transacao.setPrecoUnitario(precoUnitario);

        return transacaoRepository.save(transacao);
    }
}