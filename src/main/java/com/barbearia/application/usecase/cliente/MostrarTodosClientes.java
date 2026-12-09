package com.barbearia.application.usecase.cliente;

import java.util.List;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.response.ClienteResponse;
import com.barbearia.domain.repository.ClienteRepository;

@Service
public class MostrarTodosClientes {
	
	private final ClienteRepository repository;

	public MostrarTodosClientes(ClienteRepository repository) {
		super();
		this.repository = repository;
	}
	
	public List<ClienteResponse> findAll() {
		return repository.findAll().stream()
				.map(ClienteResponse::from).toList();
		}
}
