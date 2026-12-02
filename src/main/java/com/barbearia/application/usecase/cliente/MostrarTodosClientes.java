package com.barbearia.application.usecase.cliente;

import java.util.List;

import org.springframework.stereotype.Service;

import com.barbearia.domain.entity.cliente.Cliente;
import com.barbearia.domain.repository.ClienteRepository;

@Service
public class MostrarTodosClientes {
	
	private final ClienteRepository repository;

	public MostrarTodosClientes(ClienteRepository repository) {
		super();
		this.repository = repository;
	}
	
	public List<Cliente> findAll() {
		return repository.findAll();
	}

}
