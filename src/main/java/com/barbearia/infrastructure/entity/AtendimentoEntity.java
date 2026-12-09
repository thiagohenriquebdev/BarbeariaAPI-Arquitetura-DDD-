package com.barbearia.infrastructure.entity;

import java.time.Instant;
import java.util.UUID;

import com.barbearia.domain.enums.StatusAtendimento;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table (name = "atendimento")
public class AtendimentoEntity {

	@Id
	private UUID id;
	
	
	private Instant dataChegada;
	
	
	private Instant dataAtendimento;
	
	
	private Instant terminioAtendimento;
	
	@Enumerated(EnumType.STRING)
	private StatusAtendimento statusAtendimento;
	
	@ManyToOne
	@JoinColumn(name = "cliente_id")
	private ClienteEntity cliente;
	
	public AtendimentoEntity() {
	}
	
	public AtendimentoEntity(UUID id, Instant dataChegada, Instant dataAtendimento, Instant terminioAtendimento,
			StatusAtendimento statusAtendimento,ClienteEntity cliente) {
		super();
		this.id = id;
		this.dataChegada = dataChegada;
		this.dataAtendimento = dataAtendimento;
		this.terminioAtendimento = terminioAtendimento;
		this.statusAtendimento = statusAtendimento;
		this.cliente=cliente;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public Instant getDataChegada() {
		return dataChegada;
	}

	public void setDataChegada(Instant dataChegada) {
		this.dataChegada = dataChegada;
	}

	public Instant getDataAtendimento() {
		return dataAtendimento;
	}

	public void setDataAtendimento(Instant dataAtendimento) {
		this.dataAtendimento = dataAtendimento;
	}

	public Instant getTerminioAtendimento() {
		return terminioAtendimento;
	}

	public void setTerminioAtendimento(Instant terminioAtendimento) {
		this.terminioAtendimento = terminioAtendimento;
	}

	public StatusAtendimento getStatusAtendimento() {
		return statusAtendimento;
	}

	public void setStatusAtendimento(StatusAtendimento statusAtendimento) {
		this.statusAtendimento = statusAtendimento;
	}

	public ClienteEntity getClienteEntity() {
		return cliente;
	}

	public void setClienteEntity(ClienteEntity cliente) {
		this.cliente = cliente;
	}
	
	
	
	
}