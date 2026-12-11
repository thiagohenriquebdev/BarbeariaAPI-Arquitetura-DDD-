package com.barbearia.domain.repository;

import java.util.List;
import java.util.Optional;

import com.barbearia.domain.enums.StatusAtendimento;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.atendimento.AtendimentoId;

public interface AtendimentoRepository {
	
	Atendimento salvar(Atendimento atendimento);
	
	Optional<Atendimento> findFirstStatusAtendimentoOrderByDataChegadaAsc(StatusAtendimento status);

	Optional<Atendimento> findById(AtendimentoId id);
	
	List<Atendimento> findAll();
	
	void remove(AtendimentoId id);
}
