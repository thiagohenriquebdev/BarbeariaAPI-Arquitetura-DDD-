package com.barbearia.domain.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.model.cliente.ClienteId;

public interface ClienteRepository {

	Cliente salvar(Cliente cliente);
	
	Optional<Cliente> findById(ClienteId id);
	
	List<Cliente> findAll();
	
	void remove (UUID id);
}
