package com.barbearia.domain.entity.categoria;

import java.util.Objects;
import java.util.UUID;

import jakarta.persistence.Embeddable;

@Embeddable
public record CategoriaId(UUID valor) {

    public CategoriaId {
        Objects.requireNonNull(valor, "ID não pode ser nulo");
    }
	
	public CategoriaId() {
		this(UUID.randomUUID());
	}
}
