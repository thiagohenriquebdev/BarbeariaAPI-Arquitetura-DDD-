package com.barbearia.application.dto.response;

import java.time.Instant;
import java.util.UUID;

import com.barbearia.domain.enums.FormaPagamento;
import com.barbearia.domain.enums.StatusPagamento;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.model.pagamento.Pagamento;
import com.fasterxml.jackson.annotation.JsonFormat;

public record PagamentoResponse(UUID pagamentoId,UUID atendimentoId,String nomeCliente,
		double valorTotal,
		FormaPagamento formaPagamento,
		StatusPagamento statusPagamento,

@JsonFormat(shape = JsonFormat.Shape.STRING,pattern = "dd/MM/yyyy HH:mm:ss",timezone = "America/Sao_Paulo")		
Instant terminioAtendimento ){

	public static PagamentoResponse from(Pagamento pagamento,Cliente cliente,Atendimento atendimento) {
		return new PagamentoResponse(
				pagamento.getId().id(),
				atendimento.getId().id(),
				cliente.getNome(),
				pagamento.getValorTotal(),
				pagamento.getFormaPagamento(),
				pagamento.getStatusPagamento(),
				atendimento.getTerminioAtendimento());	
			
	}
}
