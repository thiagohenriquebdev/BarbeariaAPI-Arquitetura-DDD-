package com.barbearia.application.usecase.categoria;

import java.util.List;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.response.CategoriaResponse;
import com.barbearia.domain.repository.CategoriaRepository;

@Service
public class MostrarTodasCategoria {

	private final CategoriaRepository categoriaRepository;

	public MostrarTodasCategoria(CategoriaRepository categoriaRepository) {
		super();
		this.categoriaRepository = categoriaRepository;
	}
	
	public List<CategoriaResponse> findAll() {
		return categoriaRepository.findAll()
				.stream()
				.map(CategoriaResponse::from)
				.toList();
	}
}
