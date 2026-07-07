package com.investimentos.api.repository;

import com.investimentos.api.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {

    List<Transacao> findByClienteId(Long clienteID);
}
