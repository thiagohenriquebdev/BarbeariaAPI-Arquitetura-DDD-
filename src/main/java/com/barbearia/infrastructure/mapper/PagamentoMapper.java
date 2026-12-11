package com.barbearia.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.barbearia.domain.model.atendimento.AtendimentoId;
import com.barbearia.domain.model.pagamento.Pagamento;
import com.barbearia.domain.model.pagamento.PagamentoId;
import com.barbearia.infrastructure.entity.AtendimentoEntity;
import com.barbearia.infrastructure.entity.PagamentoEntity;

@Component
public class PagamentoMapper {
	
	public PagamentoEntity toEntity(Pagamento obj,AtendimentoEntity entity) {
		
		PagamentoEntity pagamento = new PagamentoEntity();
		
		pagamento.setId(obj.getId().id());
		pagamento.setAtendimento(entity);
		pagamento.setValorTotal(obj.getValorTotal());
		pagamento.setStatusPagamento(obj.getStatusPagamento());
		pagamento.setFormaPagamento(obj.getFormaPagamento());
		
		return pagamento;
	}
	
	public Pagamento toDomain(PagamentoEntity obj) {
		
		return new Pagamento(
				new PagamentoId(obj.getId())
				,new AtendimentoId(obj.getAtendimento().getId())
				,obj.getValorTotal()
				,obj.getStatusPagamento()
				,obj.getFormaPagamento());
		
	}

}
