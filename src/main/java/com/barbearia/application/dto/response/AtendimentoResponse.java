package com.barbearia.application.dto.response;

import java.time.Instant;
import java.util.UUID;

import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.cliente.Cliente;
import com.fasterxml.jackson.annotation.JsonFormat;

public record AtendimentoResponse(UUID id,String nomeCliente,	

@JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd/MM/yyyy HH:mm:ss",timezone = "America/Sao_Paulo")		
Instant dataChegada,
@JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd/MM/yyyy HH:mm:ss",timezone = "America/Sao_Paulo")		
Instant inicioAtendimento,
@JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd/MM/yyyy HH:mm:ss",timezone = "America/Sao_Paulo")		
Instant terminioAtendimento){
	
	public static AtendimentoResponse from(Atendimento atendimento , Cliente cliente) {
		return new AtendimentoResponse(atendimento.getId().id()
				,cliente.getNome()
				,atendimento.getDataChegada()
				,atendimento.getDataAtendimento()
				,atendimento.getTerminioAtendimento());
	}
}
