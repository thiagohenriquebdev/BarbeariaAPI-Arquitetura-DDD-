package com.barbearia.application.usecase.categoria;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.request.CategoriaRequest;
import com.barbearia.application.dto.response.CategoriaResponse;
import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.repository.CategoriaRepository;

@Service
public class AdicionarCategoria {
	
	private final CategoriaRepository categoriaRepository;

	public AdicionarCategoria(CategoriaRepository categoriaRepository) {
		super();
		this.categoriaRepository = categoriaRepository;
	}
	
	public CategoriaResponse salvar(CategoriaRequest obj) {
		
		 Categoria categoria = new Categoria(obj.nome());
		 
		  categoriaRepository.insert(categoria);
		  
		  return CategoriaResponse.from(categoria);
	}

}
