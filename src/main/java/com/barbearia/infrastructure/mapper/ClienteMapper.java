package com.barbearia.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.model.cliente.ClienteId;
import com.barbearia.infrastructure.entity.ClienteEntity;

@Component
public class ClienteMapper {

	public ClienteEntity toEntity(Cliente cliente) {
		
		ClienteEntity entity = new ClienteEntity();
		
		entity.setId(cliente.getId().id());
		entity.setNome(cliente.getNome());

		
		return entity;
		
	}
	
	public Cliente toDomain(ClienteEntity entity) {
		
		return new Cliente(new ClienteId(entity.getId())
				,entity.getNome());
				
		
	}

}
