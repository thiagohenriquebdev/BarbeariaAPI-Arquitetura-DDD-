package com.barbearia.domain.entity.categoria;

import java.util.UUID;

import com.barbearia.domain.exception.CategoriaException;


public class Categoria {


	private CategoriaId id;
	
	private String nome;

	public Categoria(CategoriaId id,String nome) {
		if (nome == null) {
			throw new CategoriaException("Nome E Obrigatorio!!!");
		}
		this.id = id;
		this.nome = nome;
	}
	
	public Categoria(String nome) {
		
		this(new CategoriaId(),nome);
	}

	public CategoriaId getId() {
		return id;
	}

	public void setId(CategoriaId id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	
	

	
	
	
}
