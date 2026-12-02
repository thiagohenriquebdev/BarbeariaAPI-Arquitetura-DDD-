package com.barbearia.application.usecase.cliente;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.request.ClienteRequest;
import com.barbearia.domain.entity.atendimento.AtendimentoId;
import com.barbearia.domain.entity.cliente.Cliente;
import com.barbearia.domain.repository.ClienteRepository;

@Service
public class CadastrarCliente {
	
	private final ClienteRepository repository;

	public CadastrarCliente(ClienteRepository repository) {
		super();
		this.repository = repository;
	}
	
	public Cliente insert(ClienteRequest obj) {
		
		Cliente cliente = new Cliente(obj.nome());
		
		return repository.insert(cliente);
	}

}
