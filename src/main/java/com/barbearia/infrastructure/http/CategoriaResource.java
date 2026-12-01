package com.barbearia.infrastructure.http;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbearia.application.dto.request.CategoriaRequest;
import com.barbearia.application.dto.response.CategoriaResponse;
import com.barbearia.application.service.CategoriaService;
import com.barbearia.domain.entity.categoria.Categoria;

@RestController
@RequestMapping ("/categoria")
public class CategoriaResource {
	
	private final CategoriaService service;

	public CategoriaResource(CategoriaService service) {
		super();
		this.service = service;
	}
	
	@GetMapping
	public ResponseEntity<List<CategoriaResponse>> findAll() {
		return ResponseEntity.ok().body(service.findAll());
	}
	
	@PostMapping
	public ResponseEntity<Categoria> insert(@RequestBody CategoriaRequest obj) {
	
		return ResponseEntity.ok().body(service.insert(obj));

	}
}
