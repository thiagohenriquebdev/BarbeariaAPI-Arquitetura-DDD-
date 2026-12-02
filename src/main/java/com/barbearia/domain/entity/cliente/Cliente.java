package com.barbearia.domain.entity.cliente;

public class Cliente {
	
	private ClienteId id;
	private String nome;
	
	
	public Cliente(ClienteId id, String nome) {
		super();
		this.id = id;
		this.nome = nome;

	}

	public Cliente(String nome) {
		this(new ClienteId(),nome);
	}

	public ClienteId getId() {
		return id;
	}

	public void setId(ClienteId id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
}
