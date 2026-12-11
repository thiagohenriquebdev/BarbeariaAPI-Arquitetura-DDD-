package com.barbearia.infrastructure.repository.pagamento;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.barbearia.infrastructure.entity.PagamentoEntity;

public interface PagamentoJpaRepository extends JpaRepository<PagamentoEntity,UUID> {

}
