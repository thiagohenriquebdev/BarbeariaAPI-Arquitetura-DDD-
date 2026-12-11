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

import com.barbearia.application.dto.request.AdicionarAoAtendimentoRequest;
import com.barbearia.application.dto.response.AtendimentoResponse;
import com.barbearia.application.usecase.atendimento.AdicionarAoAtendimento;
import com.barbearia.application.usecase.atendimento.ChamarProximo;
import com.barbearia.application.usecase.atendimento.ClienteEmAtendimento;
import com.barbearia.application.usecase.atendimento.ExcluirAtendimento;
import com.barbearia.application.usecase.atendimento.MostrarTodosAtendimento;
import com.barbearia.application.usecase.atendimento.RemoverDaFila;

@RestController
@RequestMapping ("/atendimento")
public class AtendimentoResource {
	
	private final ChamarProximo chamarProximo;
	private final RemoverDaFila removerDaFila;
	private final MostrarTodosAtendimento mostrarTodosAtendimento;
	private final AdicionarAoAtendimento adicionarAoAtendimento;
	private final ClienteEmAtendimento clienteEmAtendimento;
	private final ExcluirAtendimento excluirAtendimento;

	public AtendimentoResource(ChamarProximo chamarProximo, RemoverDaFila removerDaFila,
			MostrarTodosAtendimento mostrarTodosAtendimento, AdicionarAoAtendimento adicionarAoAtendimento,
			ClienteEmAtendimento clienteEmAtendimento, ExcluirAtendimento excluirAtendimento) {
		super();
		this.chamarProximo = chamarProximo;
		this.removerDaFila = removerDaFila;
		this.mostrarTodosAtendimento = mostrarTodosAtendimento;
		this.adicionarAoAtendimento = adicionarAoAtendimento;
		this.clienteEmAtendimento = clienteEmAtendimento;
		this.excluirAtendimento = excluirAtendimento;
	}

	@GetMapping
	public ResponseEntity<List<AtendimentoResponse>> findAll() {
		 return ResponseEntity.ok().body(mostrarTodosAtendimento.findAll());
	}
	
	@GetMapping ("/buscar-atendimento")
	public ResponseEntity<AtendimentoResponse> buscarEmAtendimento() {
		return ResponseEntity.ok().body(clienteEmAtendimento.buscarEmAtendimento());
	}
	
	@PutMapping ("/chamar-proximo")
	public ResponseEntity<AtendimentoResponse> chamarProximo() {
		return ResponseEntity.ok().body(chamarProximo.chamarProximo());
	}
	
	@PutMapping("/{id}/adiciona-produto")
	public ResponseEntity<AtendimentoResponse> adicionarProduto(@PathVariable UUID id,@RequestBody AdicionarAoAtendimentoRequest request) {
		return ResponseEntity.ok().body(adicionarAoAtendimento.adicionar(id, request));
	}

	@PutMapping ("/{id}/cancelar")
	public ResponseEntity<Void> cancelar(@PathVariable UUID id) {
		removerDaFila.cancelar(id);
		
		return ResponseEntity.ok().build();
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> remover(@PathVariable UUID id) {
		excluirAtendimento.excluirAtendimento(id);
		
		return ResponseEntity.noContent().build();
	}




}
