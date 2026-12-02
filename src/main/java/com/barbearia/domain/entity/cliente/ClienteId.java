package com.barbearia.domain.entity.cliente;

import java.util.Objects;
import java.util.UUID;

public record ClienteId(UUID id) {

	public ClienteId {
		Objects.requireNonNull(id,"ID Not Null");
	}
	
	public ClienteId() {
		this(UUID.randomUUID());
	}
}
