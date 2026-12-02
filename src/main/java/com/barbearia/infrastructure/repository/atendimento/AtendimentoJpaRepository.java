package com.barbearia.infrastructure.repository.atendimento;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.barbearia.infrastructure.entity.AtendimentoEntity;

public interface AtendimentoJpaRepository extends JpaRepository<AtendimentoEntity,UUID> {

}
