package com.barbearia.domain.model.atendimento_produto;

import java.util.Objects;
import java.util.UUID;

public record AtendimentoProdutoId(UUID id) {

	public AtendimentoProdutoId {
		Objects.requireNonNull(id, "ID Not Null!");
	}
	
	public AtendimentoProdutoId () {
		this(UUID.randomUUID());
	}
}
