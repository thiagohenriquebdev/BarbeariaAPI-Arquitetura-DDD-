package com.barbearia.application.usecase.atendimento;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.response.AtendimentoResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.enums.StatusAtendimento;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.cliente.Cliente;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.domain.repository.ClienteRepository;

@Service
public class ClienteEmAtendimento {

	private final AtendimentoRepository atendimentoRepository;
	private final ClienteRepository clienteRepository;

	public ClienteEmAtendimento(AtendimentoRepository atendimentoRepository, ClienteRepository clienteRepository) {
		super();
		this.atendimentoRepository = atendimentoRepository;
		this.clienteRepository = clienteRepository;
	}

	public AtendimentoResponse buscarEmAtendimento() {
		
		Atendimento atendimento=atendimentoRepository
				.findFirstStatusAtendimentoOrderByDataChegadaAsc(StatusAtendimento.ATENDIMENTO_EM_ANDAMENTO)
				.orElseThrow(() -> new ApplicationException("Nenhum Cliente em Atendimento"));
		
		Cliente cliente = clienteRepository.findById(atendimento.getClienteId())
				.orElseThrow(() -> new ApplicationException("Cliente Com Nome Null!!!"));
		
		return AtendimentoResponse.from(atendimento, cliente);
	}
}
