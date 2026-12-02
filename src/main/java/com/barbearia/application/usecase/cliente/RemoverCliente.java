package com.barbearia.application.usecase.cliente;

import org.springframework.stereotype.Service;

import com.barbearia.domain.entity.cliente.ClienteId;
import com.barbearia.domain.repository.ClienteRepository;

@Service
public class RemoverCliente {

	
	private final ClienteRepository repository;

	public RemoverCliente(ClienteRepository repository) {
		super();
		this.repository = repository;
	}
	
	public void remover(ClienteId id) {
		repository.remove(id);
	}
}
