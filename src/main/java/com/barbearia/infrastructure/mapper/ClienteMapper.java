package com.barbearia.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.barbearia.domain.entity.cliente.Cliente;
import com.barbearia.domain.entity.cliente.ClienteId;
import com.barbearia.infrastructure.entity.AtendimentoEntity;
import com.barbearia.infrastructure.entity.ClienteEntity;

@Component
public class ClienteMapper {
	
	private final AtendimentoMapper atendimentoMapper;

	ClienteMapper(AtendimentoMapper atendimentoMapper) {
		this.atendimentoMapper = atendimentoMapper;
	}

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
