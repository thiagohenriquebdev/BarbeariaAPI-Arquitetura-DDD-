package com.barbearia.infrastructure.web.http;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbearia.application.dto.request.CadastrarProdutoRequest;
import com.barbearia.application.dto.response.ProdutoResponse;
import com.barbearia.application.usecase.produto.CadastrarProduto;
import com.barbearia.application.usecase.produto.BuscarProduto;
import com.barbearia.application.usecase.produto.MostrarTodosProduto;


@RestController
@RequestMapping ("/produto")
public class ProdutoResource {

	private final MostrarTodosProduto mostrarTodosProduto;
	private final BuscarProduto buscarProduto;
	private final CadastrarProduto cadastrarProduto;

	public ProdutoResource(MostrarTodosProduto mostrarTodosProduto,BuscarProduto buscarProduto,CadastrarProduto cadastrarProduto) {
		super();
		this.mostrarTodosProduto = mostrarTodosProduto;
		this.buscarProduto = buscarProduto;
		this.cadastrarProduto =cadastrarProduto;
	}

	@GetMapping
	public ResponseEntity<List<ProdutoResponse>> findAll() {
		
		return ResponseEntity.ok().body(mostrarTodosProduto.findAll());
	}
	
	@GetMapping ("/{id}")
	public ResponseEntity<ProdutoResponse> findById(@PathVariable UUID id) {
		return ResponseEntity.ok().body(buscarProduto.findById(id));
	}
	
	@PostMapping
	public ResponseEntity<ProdutoResponse> salvar(@RequestBody CadastrarProdutoRequest obj) {	
		return ResponseEntity.ok().body(cadastrarProduto.salvar(obj));	
	}
	

	
}
