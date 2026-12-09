package com.barbearia.infrastructure.http;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbearia.application.dto.response.AtendimentoResponse;
import com.barbearia.application.usecase.atendimento.ChamarProximo;
import com.barbearia.application.usecase.atendimento.MostrarTodosAtendimento;
import com.barbearia.application.usecase.atendimento.RemoverDaFila;

@RestController
@RequestMapping ("/atendimento")
public class AtendimentoResource {
	
	private final ChamarProximo chamarProximo;
	private final RemoverDaFila removerDaFila;
	private final MostrarTodosAtendimento mostrarTodosAtendimento;

	
	
	public AtendimentoResource(ChamarProximo chamarProximo,RemoverDaFila removerDaFila,
			MostrarTodosAtendimento mostrarTodosAtendimento) {
		super();
		this.chamarProximo = chamarProximo;
		this.removerDaFila=removerDaFila;
		this.mostrarTodosAtendimento=mostrarTodosAtendimento;
	}
	
	@GetMapping
	public ResponseEntity<List<AtendimentoResponse>> findAll() {
		 return ResponseEntity.ok().body(mostrarTodosAtendimento.findAll());
	}
	
	@PutMapping ("/chamar-proximo")
	public ResponseEntity<AtendimentoResponse> chamarProximo() {
		return ResponseEntity.ok().body(chamarProximo.chamarProximo());
	}
	
	@DeleteMapping ("/{id}/cancelar")
	public ResponseEntity<Void> cancelar (@PathVariable UUID id) {
		removerDaFila.cancelar(id);
		
		return ResponseEntity.noContent().build();
	}




}
