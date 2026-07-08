package com.investimentos.api.service;

import com.investimentos.api.dto.PosicaoCarteiraResponse;
import com.investimentos.api.model.Cliente;
import com.investimentos.api.model.HistoricoPatrimonio;
import com.investimentos.api.repository.ClienteRepository;
import com.investimentos.api.repository.HistoricoPatrimonioRepository;
import com.investimentos.api.repository.TransacaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HistoricoService {

    private final ClienteRepository clienteRepository;
    private final TransacaoRepository transacaoRepository;
    private final HistoricoPatrimonioRepository historicoPatrimonioRepository;

    @Transactional
    public HistoricoPatrimonio registrarFotoPatrimonio(Long clienteId) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        // Busca a carteira atual
        List<PosicaoCarteiraResponse> carteira = transacaoRepository.buscarCarteiraPorCliente(clienteId);

        // Calcula o valor total dos ativos (Quantidade * Preço Fictício/Atual)
        // Para simplificar, estamos considerando o valor de R$ 1 por ação na foto,
        // mas no mundo real buscaríamos a cotação do dia.
        BigDecimal valorAtivos = carteira.stream()
                .map(PosicaoCarteiraResponse::quantidadeTotal) // Pega a quantidade
                .reduce(BigDecimal.ZERO, BigDecimal::add); // Soma tudo

        BigDecimal saldoCaixa = cliente.getSaldoCaixa();
        BigDecimal patrimonioTotal = saldoCaixa.add(valorAtivos);

        HistoricoPatrimonio historico = new HistoricoPatrimonio();
        historico.setCliente(cliente);
        historico.setDataReferencia(LocalDate.now());
        historico.setSaldoCaixa(saldoCaixa);
        historico.setValorTotalAtivos(valorAtivos);
        historico.setPatrimonioTotal(patrimonioTotal);

        return historicoPatrimonioRepository.save(historico);
    }
}