package com.barbearia.domain.model.pagamento;

import java.util.Objects;
import java.util.UUID;

public record PagamentoId(UUID id) {

	public PagamentoId {
		Objects.requireNonNull(id,"ID Null!");
	}
	
	public PagamentoId () {
		this(UUID.randomUUID());
	}
}
