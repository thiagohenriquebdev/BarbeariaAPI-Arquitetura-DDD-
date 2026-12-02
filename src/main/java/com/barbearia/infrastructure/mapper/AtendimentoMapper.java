package com.barbearia.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.barbearia.domain.entity.atendimento.Atendimento;
import com.barbearia.domain.entity.atendimento.AtendimentoId;
import com.barbearia.domain.entity.cliente.ClienteId;
import com.barbearia.infrastructure.entity.AtendimentoEntity;
import com.barbearia.infrastructure.entity.ClienteEntity;

@Component
public class AtendimentoMapper {
	
	public AtendimentoEntity toEntity(Atendimento atendimento,ClienteEntity clienteEntity) {
		
		AtendimentoEntity entity = new AtendimentoEntity();
		
		entity.setId(atendimento.getId().id());
		entity.setDataChegada(atendimento.getDataChegada());
		entity.setDataAtendimento(atendimento.getDataAtendimento());
		entity.setTerminioAtendimento(atendimento.getTerminioAtendimento());
		entity.setStatusAtendimento(atendimento.getStatusAtendimento());
		entity.setClienteEntity(clienteEntity);

		
		return entity;
	}
	
	public Atendimento toDomain(AtendimentoEntity entity) {
		return new Atendimento(new AtendimentoId(entity.getId()),
				new ClienteId(entity.getClienteEntity().getId()),
				entity.getDataChegada(),
				entity.getDataAtendimento(),
				entity.getTerminioAtendimento(),
				entity.getStatusAtendimento());

				
				
	}

}
