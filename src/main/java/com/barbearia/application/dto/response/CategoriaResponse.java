package com.barbearia.application.dto.response;

import java.util.UUID;

import com.barbearia.domain.entity.categoria.Categoria;

public record CategoriaResponse(String nome,
								UUID categoriaId) {
	
	
	public static CategoriaResponse from (Categoria categoria) {
		
		return new CategoriaResponse(categoria.getNome(),categoria.getId().valor());
	}

}
