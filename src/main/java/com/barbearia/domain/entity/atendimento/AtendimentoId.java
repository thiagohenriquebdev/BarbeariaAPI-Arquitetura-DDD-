package com.barbearia.domain.entity.atendimento;

import java.util.Objects;
import java.util.UUID;

public record AtendimentoId(UUID id) {

	public AtendimentoId {
		Objects.requireNonNull(id,"ID Not Null");
	}
	
	public AtendimentoId () {
		this(UUID.randomUUID());
	}
	
}
