package com.barbearia.application.usecase.atendimento;

import java.time.Instant;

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
				.orElseThrow(() -> new ApplicationException ("Atendimento não encontrado"));
				
		
		
		Atendimento obj = new Atendimento(
				atendimento.getId(),
				atendimento.getClienteId(),
				atendimento.getDataChegada(),
				Instant.now(),
				null,
				StatusAtendimento.ATENDIMENTO_EM_ANDAMENTO);
		
		Cliente cliente = clienteRepository.findById(atendimento.getClienteId())
				.orElseThrow(() -> new ApplicationException("Id Null!")); 
		
		 Atendimento entidade =atendimentoRepository.salvar(obj);
		 

			
			return new AtendimentoResponse(entidade.getId().id()
					,cliente.getNome()
					,entidade.getDataChegada()
					,entidade.getDataAtendimento()
					,entidade.getTerminioAtendimento());
		 
		 
	}
}


