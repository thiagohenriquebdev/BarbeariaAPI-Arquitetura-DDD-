package com.barbearia.infrastructure.entity;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table (name = "categoria")
public class CategoriaEntity {
	
	@Id
	private UUID id;

	private String nome;
	
	@OneToMany
	private Set<ProdutoEntity> produto = new HashSet<>();
	
	public CategoriaEntity() {
	}
	
	public CategoriaEntity(UUID id, String nome, Set<ProdutoEntity> produto) {
		super();
		this.id = id;
		this.nome = nome;
		this.produto = produto;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Set<ProdutoEntity> getProduto() {
		return produto;
	}

	public void setProduto(Set<ProdutoEntity> produto) {
		this.produto = produto;
	}
	
	
}
