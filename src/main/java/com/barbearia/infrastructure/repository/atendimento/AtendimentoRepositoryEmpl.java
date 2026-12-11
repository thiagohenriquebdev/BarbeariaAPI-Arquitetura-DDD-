package com.barbearia.infrastructure.repository.atendimento;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.barbearia.domain.enums.StatusAtendimento;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.atendimento.AtendimentoId;
import com.barbearia.domain.repository.AtendimentoRepository;
import com.barbearia.infrastructure.entity.AtendimentoEntity;
import com.barbearia.infrastructure.entity.ClienteEntity;
import com.barbearia.infrastructure.exception.InfrastructureException;
import com.barbearia.infrastructure.mapper.AtendimentoMapper;
import com.barbearia.infrastructure.repository.cliente.ClienteJpaRepository;

@Repository
public class AtendimentoRepositoryEmpl implements AtendimentoRepository {
	
	
	private final AtendimentoMapper atendimentoMapper;
	private final AtendimentoJpaRepository atendimentoJpaRepository;
	private final ClienteJpaRepository clienteJpaRepository;
	
	public AtendimentoRepositoryEmpl(AtendimentoMapper atendimentoMapper,
			AtendimentoJpaRepository atendimentoJpaRepository, ClienteJpaRepository clienteJpaRepository) {
		super();
		this.atendimentoMapper = atendimentoMapper;
		this.atendimentoJpaRepository = atendimentoJpaRepository;
		this.clienteJpaRepository = clienteJpaRepository;
	}

	@Override
	public List<Atendimento> findAll() {
		return atendimentoJpaRepository.findAll().stream()
				.map(atendimentoMapper::toDomain).toList();
	}

    @Override
    public Optional<Atendimento> findFirstStatusAtendimentoOrderByDataChegadaAsc(StatusAtendimento status) {
        return atendimentoJpaRepository
                .findFirstByStatusAtendimentoOrderByDataChegadaAsc(status)   
                .map(atendimentoMapper::toDomain);                          
                                                               
    }
	
	@Override
	public Atendimento salvar(Atendimento atendimento) {
		
		UUID clienteId = atendimento.getClienteId().id(); 
		
		ClienteEntity cliente = clienteJpaRepository.findById(clienteId).orElseThrow(()
				-> new InfrastructureException("Cliente Não encontrado"));
		
		AtendimentoEntity atendimentoEntity = atendimentoMapper.toEntity(atendimento, cliente);
		
		AtendimentoEntity salvo = atendimentoJpaRepository.save(atendimentoEntity);
		
		return atendimentoMapper.toDomain(salvo);
	}
	
	@Override
	public Optional<Atendimento> findById(AtendimentoId id) {
		return atendimentoJpaRepository.findById(id.id()).map(atendimentoMapper::toDomain);	 
	}
	
	@Override
	public void remove(AtendimentoId atendimentoId) {

		atendimentoJpaRepository.deleteById(atendimentoId.id());
	}
	
	

}
