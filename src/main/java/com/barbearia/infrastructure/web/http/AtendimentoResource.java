package com.barbearia.infrastructure.web.http;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbearia.application.dto.request.AdicionarProdutoRequest;
import com.barbearia.application.dto.response.AtendimentoResponse;
import com.barbearia.application.usecase.atendimento.AdicionarProdutoAoAtendimento;
import com.barbearia.application.usecase.atendimento.BuscarAtendimentoAtual;
import com.barbearia.application.usecase.atendimento.CancelarAtendimento;
import com.barbearia.application.usecase.atendimento.ChamarProximoCliente;
import com.barbearia.application.usecase.atendimento.ExcluirAtendimento;
import com.barbearia.application.usecase.atendimento.ListarAtendimentos;

@RestController
@RequestMapping ("/atendimento")
public class AtendimentoResource {
	
	private final ChamarProximoCliente chamarProximoCliente;
	private final CancelarAtendimento cancelarAtendimento;
	private final ListarAtendimentos listarAtendimentos;
	private final AdicionarProdutoAoAtendimento adicionarProdutoAoAtendimento;
	private final BuscarAtendimentoAtual buscarAtendimentoAtual;
	private final ExcluirAtendimento excluirAtendimento;

	public AtendimentoResource(ChamarProximoCliente chamarProximoCliente, CancelarAtendimento cancelarAtendimento,
			ListarAtendimentos listarAtendimentos, AdicionarProdutoAoAtendimento adicionarProdutoAoAtendimento,
			BuscarAtendimentoAtual buscarAtendimentoAtual, ExcluirAtendimento excluirAtendimento) {
		super();
		this.chamarProximoCliente = chamarProximoCliente;
		this.cancelarAtendimento = cancelarAtendimento;
		this.listarAtendimentos = listarAtendimentos;
		this.adicionarProdutoAoAtendimento = adicionarProdutoAoAtendimento;
		this.buscarAtendimentoAtual = buscarAtendimentoAtual;
		this.excluirAtendimento = excluirAtendimento;
	}

	@GetMapping
	public ResponseEntity<List<AtendimentoResponse>> listar() {
		 return ResponseEntity.ok().body(listarAtendimentos.listar());
	}	
	
	@GetMapping ("/atual")
	public ResponseEntity<AtendimentoResponse> buscar() {
		return ResponseEntity.ok().body(buscarAtendimentoAtual.buscar());
	}
	
	@PutMapping ("/chamar-proximo")
	public ResponseEntity<AtendimentoResponse> chamar() {
		return ResponseEntity.ok().body(chamarProximoCliente.chamar());
	}
	
	@PutMapping("/{id}/adiciona-produto")
	public ResponseEntity<AtendimentoResponse> adicionar(@PathVariable UUID id,@RequestBody AdicionarProdutoRequest request) {
		return ResponseEntity.ok().body(adicionarProdutoAoAtendimento.adicionar(id, request));
	}

	@PutMapping ("/{id}/cancelar")
	public ResponseEntity<Void> cancelar(@PathVariable UUID id) {
		cancelarAtendimento.cancelar(id);
		
		return ResponseEntity.ok().build();
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> excluir(@PathVariable UUID id) {
		excluirAtendimento.excluir(id);
		
		return ResponseEntity.noContent().build();
	}




}
