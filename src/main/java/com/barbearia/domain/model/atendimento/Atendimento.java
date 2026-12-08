package com.barbearia.domain.model.atendimento;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import com.barbearia.domain.enums.StatusAtendimento;
import com.barbearia.domain.exception.DomainException;
import com.barbearia.domain.model.cliente.ClienteId;
import com.barbearia.domain.model.produto.ProdutoId;

public class Atendimento {

	private AtendimentoId id;
	private Instant dataChegada;
	private Instant dataAtendimento;
	private Instant terminioAtendimento;
	
	private StatusAtendimento statusAtendimento;
	private ClienteId clienteId;
	private List<ItemAtendimento> items = new ArrayList<>();
	
	public Atendimento(AtendimentoId id,ClienteId clienteId, Instant dataChegada, Instant dataAtendimento, Instant terminioAtendimento,
			StatusAtendimento statusAtendimento) {
		super();
		this.id = id;
		this.clienteId=clienteId;
		this.dataChegada = dataChegada;
		this.dataAtendimento = dataAtendimento;
		this.terminioAtendimento = terminioAtendimento;
		this.statusAtendimento = statusAtendimento;
	}
	
	public Atendimento(ClienteId clienteId) {
		this(new AtendimentoId(),clienteId,Instant.now(),null,null,StatusAtendimento.AGUARDANDO_FILA);
	}

	public AtendimentoId getId() {
		return id;
	}

	public void setId(AtendimentoId id) {
		this.id = id;
	}

	public ClienteId getClienteId() {
		return clienteId;
	}

	public void setClienteId(ClienteId clienteId) {
		this.clienteId = clienteId;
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
	
	public void AdicionarProduto(ProdutoId produtoId,int quantidade ,double valor_unitario) {
		
		items.add(new ItemAtendimento(produtoId, quantidade, valor_unitario));
		
	}
	
	public void cancelar() {
		if(statusAtendimento != StatusAtendimento.AGUARDANDO_FILA) {
		 throw new  DomainException("So Pode Cancelar quem esta na fila");
		}
		
		this.statusAtendimento=StatusAtendimento.CANCELADO;
	}
	
	public List<ItemAtendimento> getItems() {
		return items;
	}

	public void setItems(List<ItemAtendimento> items) {
		this.items = items;
	}

	public double getTotal() {
		return items.stream().mapToDouble(ItemAtendimento::getSubTotal).sum();
	}

}
