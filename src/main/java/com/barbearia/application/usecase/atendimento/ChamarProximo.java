package com.barbearia.application.usecase.atendimento;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.response.AtendimentoResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.enums.StatusAtendimento;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.ClienteRepository;

import jakarta.transaction.Transactional;


@Service
public class ChamarProximo {

	private final AtendimentoRepository atendimentoRepository;
	private final ClienteRepository clienteRepository;
	
	public ChamarProximo(AtendimentoRepository atendimentoRepository, ClienteRepository clienteRepository) {
		super();
		this.atendimentoRepository = atendimentoRepository;
		this.clienteRepository = clienteRepository;
	}


	@Transactional
	public AtendimentoResponse chamarProximo() {
		
		Atendimento atendimento=atendimentoRepository
				.findFirstStatusAtendimentoOrderByDataChegadaAsc(StatusAtendimento.AGUARDANDO_FILA)
				.orElseThrow(() -> new ApplicationException ("Nenhum cliente na fila"));				
		
		atendimento.iniciarAtendimento();	
				
		Cliente cliente = clienteRepository.findById(atendimento.getClienteId())
				.orElseThrow(() -> new ApplicationException("Cliente não encontrado")); 
		
		 Atendimento entidade =atendimentoRepository.salvar(atendimento);
		 		
			return  AtendimentoResponse.from(entidade, cliente); 
		 
	}
}


