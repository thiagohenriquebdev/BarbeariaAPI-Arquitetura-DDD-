package com.barbearia.infrastructure.http;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbearia.application.dto.request.ClienteRequest;
import com.barbearia.application.usecase.cliente.CadastrarCliente;
import com.barbearia.application.usecase.cliente.MostrarTodosClientes;
import com.barbearia.application.usecase.cliente.RemoverCliente;
import com.barbearia.domain.entity.cliente.Cliente;

@RestController
@RequestMapping ("/cliente")
public class ClienteResource {

	private final CadastrarCliente cadastrarCliente;
	private final MostrarTodosClientes mostrarTodosClientes;
	private final RemoverCliente removerCliente;
	public ClienteResource(CadastrarCliente cadastrarCliente, MostrarTodosClientes mostrarTodosClientes,
			RemoverCliente removerCliente) {
		super();
		this.cadastrarCliente = cadastrarCliente;
		this.mostrarTodosClientes = mostrarTodosClientes;
		this.removerCliente = removerCliente;
	}
	
	@GetMapping
	public ResponseEntity<List<Cliente>> findAll() {
		return ResponseEntity.ok().body(mostrarTodosClientes.findAll());
	}
	
	@PostMapping
	public ResponseEntity<Cliente> insert(@RequestBody ClienteRequest obj) {
		return ResponseEntity.ok().body(cadastrarCliente.insert(obj));
	}
	
	/*@DeleteMapping ("/{id}")
	public ResponseEntity<Void> remover(@PathVariable UUID id) {
		ResponseEntity.ok().body(removerCliente.remover(id));
	}*/
	
}
