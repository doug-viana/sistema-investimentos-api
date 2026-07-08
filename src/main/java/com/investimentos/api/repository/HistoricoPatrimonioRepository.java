package com.investimentos.api.repository;

import com.investimentos.api.model.HistoricoPatrimonio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoricoPatrimonioRepository extends JpaRepository<HistoricoPatrimonio, Long> {
}