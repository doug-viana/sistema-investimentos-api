package com.investimentos.api.repository;

import com.investimentos.api.dto.PosicaoCarteiraResponse;
import com.investimentos.api.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface TransacaoRepository extends JpaRepository<Transacao, Long> {

    List<Transacao> findByClienteId(Long clienteId);

    @Query("SELECT COALESCE(SUM(t.quantidade), 0) FROM Transacao t WHERE t.cliente.id = :clienteId AND t.ativo.ticker = :ticker AND t.operacao = 'COMPRA'")
    BigDecimal somarComprasPorClienteEAtivo(@Param("clienteId") Long clienteId, @Param("ticker") String ticker);

    @Query("SELECT COALESCE(SUM(t.quantidade), 0) FROM Transacao t WHERE t.cliente.id = :clienteId AND t.ativo.ticker = :ticker AND t.operacao = 'VENDA'")
    BigDecimal somarVendasPorClienteEAtivo(@Param("clienteId") Long clienteId, @Param("ticker") String ticker);

    @Query("SELECT new com.investimentos.api.dto.PosicaoCarteiraResponse(" +
            "t.ativo.ticker, t.ativo.nome, " +
            "SUM(CASE WHEN t.operacao = 'COMPRA' THEN t.quantidade ELSE -t.quantidade END)) " +
            "FROM Transacao t WHERE t.cliente.id = :clienteId " +
            "GROUP BY t.ativo.ticker, t.ativo.nome " +
            "HAVING SUM(CASE WHEN t.operacao = 'COMPRA' THEN t.quantidade ELSE -t.quantidade END) > 0")
    List<PosicaoCarteiraResponse> buscarCarteiraPorCliente(@Param("clienteId") Long clienteId);
}