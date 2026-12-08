package com.barbearia.domain.model.atendimento_produto;
import com.barbearia.domain.model.atendimento.Atendimento;
import com.barbearia.domain.model.produto.Produto;

public class AtendimentoProduto {
	
	private AtendimentoProdutoId id;
	
	private Atendimento atendimento;
	private Produto produto;
	
	public AtendimentoProduto(AtendimentoProdutoId id, Atendimento atendimento, Produto produto) {
		super();
		this.id = id;
		this.atendimento = atendimento;
		this.produto = produto;
	}
	
	public AtendimentoProduto (Atendimento atendimento, Produto produto) {
		this(new AtendimentoProdutoId(), atendimento, produto);
	}

	public AtendimentoProdutoId getId() {
		return id;
	}

	public void setId(AtendimentoProdutoId id) {
		this.id = id;
	}

	public Atendimento getAtendimento() {
		return atendimento;
	}

	public void setAtendimento(Atendimento atendimento) {
		this.atendimento = atendimento;
	}

	public Produto getProduto() {
		return produto;
	}

	public void setProduto(Produto produto) {
		this.produto = produto;
	}
	
	
	
	
}
