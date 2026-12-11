package com.barbearia.application.usecase.pagamento;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.request.PagamentoRequest;
import com.barbearia.application.dto.response.PagamentoResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.atendimento.AtendimentoId;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.model.cliente.ClienteId;
import com.barbearia.domain.model.pagamento.Pagamento;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.ClienteRepository;
import com.barbearia.domain.repository.PagamentoRepository;

import jakarta.transaction.Transactional;

@Service
public class TerminarAtendimento {

	private final PagamentoRepository pagamentoRepository;
	private final AtendimentoRepository atendimentoRepository;
	private final ClienteRepository clienteRepository;

	public TerminarAtendimento(PagamentoRepository pagamentoRepository, AtendimentoRepository atendimentoRepository,
			ClienteRepository clienteRepository) {
		super();
		this.pagamentoRepository = pagamentoRepository;
		this.atendimentoRepository = atendimentoRepository;
		this.clienteRepository = clienteRepository;
	}

	@Transactional
	public PagamentoResponse finalizarAtendimento(UUID id , PagamentoRequest request) {
		
		Atendimento atendimento = atendimentoRepository.
				findById(new AtendimentoId(id))
				.orElseThrow(() -> new ApplicationException("Atendimento Nao Encontrado"));
		
		Cliente cliente = clienteRepository.findById(new ClienteId(atendimento.getClienteId().id()))
				.orElseThrow(() -> new ApplicationException("Cliente Nao Encontrado"));
		
		atendimento.finalizar();
		
		Pagamento pagamento = new Pagamento(new AtendimentoId(atendimento.getId().id())
				,atendimento.getTotal()
				,request.formaPagamento());
		
		pagamento.confirma();

		Pagamento pagamentoSalvo = pagamentoRepository.salvar(pagamento);
		Atendimento atendimentoSalvo = atendimentoRepository.salvar(atendimento);
		
		
		return PagamentoResponse.from(pagamentoSalvo, cliente, atendimentoSalvo);
		
	}
	
	
}
