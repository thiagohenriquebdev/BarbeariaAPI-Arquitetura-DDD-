package com.barbearia.domain.entity.produto;

import java.util.Objects;
import java.util.UUID;

import jakarta.persistence.Embeddable;

@Embeddable
public record ProdutoId(UUID valor) {

    public ProdutoId {
        Objects.requireNonNull(valor, "ID não pode ser nulo");
    }
	
	public ProdutoId() {
		this(UUID.randomUUID());
	}
}
