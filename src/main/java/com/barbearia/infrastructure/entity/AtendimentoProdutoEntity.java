package com.barbearia.infrastructure.entity;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table (name ="atendimento_produto")
public class AtendimentoProdutoEntity {
	
	@Id
	private UUID id;
	
	@ManyToOne 
	@JoinColumn (name = "atendimento_id")
	private AtendimentoEntity atendimento;
	
	@ManyToOne
	@JoinColumn (name = "produto_id")
	private ProdutoEntity produto ;
	
	private int quantidade;
	
	private double valor;


	public AtendimentoProdutoEntity(UUID id, AtendimentoEntity atendimento, ProdutoEntity produto, int quantidade,
			double valor) {
		super();
		this.id = id;
		this.atendimento = atendimento;
		this.produto = produto;
		this.quantidade = quantidade;
		this.valor = valor;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public AtendimentoEntity getAtendimento() {
		return atendimento;
	}

	public void setAtendimento(AtendimentoEntity atendimento) {
		this.atendimento = atendimento;
	}

	public ProdutoEntity getProduto() {
		return produto;
	}

	public void setProduto(ProdutoEntity produto) {
		this.produto = produto;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}
	
	

}
