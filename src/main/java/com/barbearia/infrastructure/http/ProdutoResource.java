package com.barbearia.infrastructure.http;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbearia.application.dto.request.ProdutoRequest;
import com.barbearia.application.dto.response.ProdutoResponse;
import com.barbearia.application.service.ProdutoService;
import com.barbearia.domain.entity.produto.Produto;


@RestController
@RequestMapping ("/produto")
public class ProdutoResource {

	private final ProdutoService produtoService;

	public ProdutoResource(ProdutoService produtoService) {
		super();
		this.produtoService = produtoService;
	}
	
	@GetMapping
	public ResponseEntity<List<ProdutoResponse>> findAll() {
		
		return ResponseEntity.ok().body(produtoService.findAll());
	}
	
	@GetMapping (value = "/{id}")
	public ResponseEntity<Produto> findById(@PathVariable Produto id) {
		return ResponseEntity.ok().body(produtoService.findById(id.getId()));
	}
	
	@PostMapping
	public ResponseEntity<Produto> salvar(@RequestBody ProdutoRequest obj) {	
		return ResponseEntity.ok().body(produtoService.salvar(obj));	
	}
	

	
}
