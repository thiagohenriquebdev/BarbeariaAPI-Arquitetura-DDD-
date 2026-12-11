package com.barbearia.infrastructure.web.http;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.barbearia.application.dto.request.CategoriaRequest;
import com.barbearia.application.dto.response.CategoriaResponse;
import com.barbearia.application.usecase.categoria.AdicionarCategoria;
import com.barbearia.application.usecase.categoria.MostrarTodasCategoria;

@RestController
@RequestMapping ("/categoria")
public class CategoriaResource {
	
	private final MostrarTodasCategoria mostrarTodasCategoria;
	private final AdicionarCategoria adicionarCategoria;


	public CategoriaResource(MostrarTodasCategoria mostrarTodasCategoria,
			AdicionarCategoria adicionarCategoria) {
		super();
		this.mostrarTodasCategoria = mostrarTodasCategoria;
		this.adicionarCategoria = adicionarCategoria;
	}

	@GetMapping
	public ResponseEntity<List<CategoriaResponse>> findAll() {
		return ResponseEntity.ok().body(mostrarTodasCategoria.findAll());
	}
	
	@PostMapping
	public ResponseEntity<CategoriaResponse> insert(@RequestBody CategoriaRequest obj) {
	
		return ResponseEntity.ok().body(adicionarCategoria.salvar(obj));

	}
}
