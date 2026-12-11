package com.barbearia.application.usecase.categoria;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.response.CategoriaResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.categoria.CategoriaId;
import com.barbearia.domain.repository.CategoriaRepository;

@Service
public class BuscarCategoria {

	private final CategoriaRepository categoriaRepository;

	public BuscarCategoria(CategoriaRepository categoriaRepository) {
		super();
		this.categoriaRepository = categoriaRepository;
	}
	
	public CategoriaResponse findById(UUID id) {
		
		 Categoria categoria =categoriaRepository
				 .findById(new CategoriaId(id)).orElseThrow(() -> new ApplicationException("Categoria não encontrada"));
		 
		 return CategoriaResponse.from(categoria);
	}
}
