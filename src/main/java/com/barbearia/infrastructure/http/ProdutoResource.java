package com.barbearia.infrastructure.http;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbearia.application.dto.request.ProdutoRequest;
import com.barbearia.application.dto.response.ProdutoResponse;
import com.barbearia.application.usecase.produto.AdicionarProduto;
import com.barbearia.application.usecase.produto.BuscarProduto;
import com.barbearia.application.usecase.produto.MostrarTodosProduto;


@RestController
@RequestMapping ("/produto")
public class ProdutoResource {

	private final MostrarTodosProduto mostrarTodosProduto;
	private final BuscarProduto buscarProduto;
	private final AdicionarProduto adicionarProduto;

	public ProdutoResource(MostrarTodosProduto mostrarTodosProduto,BuscarProduto buscarProduto,AdicionarProduto adicionarProduto) {
		super();
		this.mostrarTodosProduto = mostrarTodosProduto;
		this.buscarProduto = buscarProduto;
		this.adicionarProduto =adicionarProduto;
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
	public ResponseEntity<ProdutoResponse> salvar(@RequestBody ProdutoRequest obj) {	
		return ResponseEntity.ok().body(adicionarProduto.salvar(obj));	
	}
	

	
}
