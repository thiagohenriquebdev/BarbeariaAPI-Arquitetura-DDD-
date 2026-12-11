package com.barbearia.infrastructure.web.http;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbearia.application.dto.request.ClienteRequest;
import com.barbearia.application.dto.response.AtendimentoResponse;
import com.barbearia.application.dto.response.ClienteResponse;
import com.barbearia.application.usecase.cliente.CadastrarCliente;
import com.barbearia.application.usecase.cliente.MostrarTodosClientes;

@RestController
@RequestMapping ("/cliente")
public class ClienteResource {


	private final CadastrarCliente cadastrarCliente;
	private final MostrarTodosClientes mostrarTodosClientes;

	public ClienteResource(CadastrarCliente cadastrarCliente, MostrarTodosClientes mostrarTodosClientes) {
		super();
		this.cadastrarCliente = cadastrarCliente;
		this.mostrarTodosClientes = mostrarTodosClientes;
	}

	@GetMapping
	public ResponseEntity<List<ClienteResponse>> findAll() {
		return ResponseEntity.ok().body(mostrarTodosClientes.findAll());
	}
	
	@PostMapping
	public ResponseEntity<AtendimentoResponse> insert(@RequestBody ClienteRequest obj) {
		
		return ResponseEntity.ok().body(cadastrarCliente.insert(obj));
		
	}
	

	
}
