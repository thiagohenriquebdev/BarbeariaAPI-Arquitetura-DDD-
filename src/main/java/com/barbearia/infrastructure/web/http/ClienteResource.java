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
import com.barbearia.application.usecase.cliente.ListarClientes;

@RestController
@RequestMapping ("/cliente")
public class ClienteResource {


	private final CadastrarCliente cadastrarCliente;
	private final ListarClientes listarClientes;

	public ClienteResource(CadastrarCliente cadastrarCliente, ListarClientes listarClientes) {
		super();
		this.cadastrarCliente = cadastrarCliente;
		this.listarClientes = listarClientes;
	}

	@GetMapping
	public ResponseEntity<List<ClienteResponse>> findAll() {
		return ResponseEntity.ok().body(listarClientes.findAll());
	}
	
	@PostMapping
	public ResponseEntity<AtendimentoResponse> insert(@RequestBody ClienteRequest obj) {
		
		return ResponseEntity.ok().body(cadastrarCliente.salvar(obj));
		
	}
	

	
}
