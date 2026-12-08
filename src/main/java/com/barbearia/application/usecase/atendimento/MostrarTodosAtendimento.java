package com.barbearia.application.usecase.atendimento;

import java.util.List;

import org.springframework.stereotype.Service;

import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.repository.AtendimentoRepository;

@Service
public class MostrarTodosAtendimento {
	
	private final AtendimentoRepository atendimentoRepository;

	public MostrarTodosAtendimento(AtendimentoRepository atendimentoRepository) {
		super();
		this.atendimentoRepository = atendimentoRepository;
	}
	
	public List<Atendimento> findAll() {
		return atendimentoRepository.findAll();
	}

}
