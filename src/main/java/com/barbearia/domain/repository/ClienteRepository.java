package com.barbearia.domain.repository;

import java.util.List;
import java.util.Optional;

import com.barbearia.domain.entity.cliente.Cliente;
import com.barbearia.domain.entity.cliente.ClienteId;

public interface ClienteRepository {

	Cliente insert(Cliente cliente);
	
	Optional<Cliente> findById(ClienteId id);
	
	List<Cliente> findAll();
	
	void remove (ClienteId id);
}
