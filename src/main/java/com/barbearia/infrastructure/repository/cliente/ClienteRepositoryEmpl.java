package com.barbearia.infrastructure.repository.cliente;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.barbearia.domain.entity.cliente.Cliente;
import com.barbearia.domain.entity.cliente.ClienteId;
import com.barbearia.domain.repository.ClienteRepository;
import com.barbearia.infrastructure.entity.AtendimentoEntity;
import com.barbearia.infrastructure.entity.ClienteEntity;
import com.barbearia.infrastructure.mapper.ClienteMapper;
import com.barbearia.infrastructure.repository.atendimento.AtendimentoJpaRepository;

@Repository
public class ClienteRepositoryEmpl implements ClienteRepository {

	private final ClienteJpaRepository clienteRepository;
	private final ClienteMapper clienteMapper;
	private final AtendimentoJpaRepository atendimentoJpaRepository;

	public ClienteRepositoryEmpl(ClienteJpaRepository clienteRepository, ClienteMapper clienteMapper,
			AtendimentoJpaRepository atendimentoJpaRepository) {
		super();
		this.clienteRepository = clienteRepository;
		this.clienteMapper = clienteMapper;
		this.atendimentoJpaRepository=atendimentoJpaRepository;
	}

	@Override
	public List<Cliente> findAll() {
		
		return clienteRepository.findAll()
				.stream()
				.map(clienteMapper::toDomain)
				.toList();
	}
	
	@Override
	public Optional<Cliente> findById(ClienteId id) {
		
		return clienteRepository.findById(id.id()).map(clienteMapper::toDomain);
	}
	
	@Override
	public Cliente insert(Cliente cliente) {
		
		ClienteEntity entity = clienteMapper.toEntity(cliente);
		
		ClienteEntity salvar = clienteRepository.save(entity);

		return clienteMapper.toDomain(salvar);
	}
	
	@Override
	public void remove(ClienteId id) {
		
		clienteRepository.deleteById(id.id());
	
	}
}
