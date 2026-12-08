package com.barbearia.domain.model.atendimento;

import com.barbearia.domain.model.produto.ProdutoId;

public class ItemAtendimento {

	private ProdutoId id;
	
	private int quantidade;
	
	private double valor_unitario;

	public ItemAtendimento(ProdutoId id, int quantidade, double valor_unitario) {
		super();
		this.id = id;
		this.quantidade = quantidade;
		this.valor_unitario = valor_unitario;
	}

	public ProdutoId getId() {
		return id;
	}

	public void setId(ProdutoId id) {
		this.id = id;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}

	public double getValor_unitario() {
		return valor_unitario;
	}

	
	public double getSubTotal() {
		return valor_unitario * quantidade;
	}
	
	
	
	
}
