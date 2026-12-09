package com.barbearia.application.dto.response;

import java.util.UUID;

import com.barbearia.domain.model.cliente.Cliente;

public record ClienteResponse(UUID ClienteId,String nome){

	public static ClienteResponse from(Cliente cliente) {
		return new ClienteResponse(cliente.getId().id(),cliente.getNome());
	}
}
