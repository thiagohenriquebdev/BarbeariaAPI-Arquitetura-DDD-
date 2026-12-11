package com.barbearia.application.usecase.categoria;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.response.CategoriaResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.categoria.CategoriaId;
import com.barbearia.domain.repository.CategoriaRepository;

import jakarta.transaction.Transactional;

@Service
public class AlterarCategoria {

	private final CategoriaRepository categoriaRepository;

	public AlterarCategoria(CategoriaRepository categoriaRepository) {
		super();
		this.categoriaRepository = categoriaRepository;
	}
	
	@Transactional
	public CategoriaResponse update(CategoriaId id,CategoriaResponse obj) {
		
		 Categoria categoria = categoriaRepository
				 .findById(id).orElseThrow(() -> new ApplicationException("Categoria não encontrada"));
		
		 categoria.setNome(obj.nome());
		
		 categoriaRepository.insert(categoria);
		 
		 return CategoriaResponse.from(categoria);
	}
}
