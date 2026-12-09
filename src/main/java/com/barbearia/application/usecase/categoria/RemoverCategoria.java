package com.barbearia.application.usecase.categoria;

import org.springframework.stereotype.Service;

import com.barbearia.domain.model.categoria.CategoriaId;
import com.barbearia.domain.repository.CategoriaRepository;

import jakarta.transaction.Transactional;

@Service
public class RemoverCategoria {

	
	private final CategoriaRepository categoriaRepository;

	public RemoverCategoria(CategoriaRepository categoriaRepository) {
		super();
		this.categoriaRepository = categoriaRepository;
	}
	
	@Transactional
	public void remover (CategoriaId id) {
		categoriaRepository.remove(id);
	}
}
