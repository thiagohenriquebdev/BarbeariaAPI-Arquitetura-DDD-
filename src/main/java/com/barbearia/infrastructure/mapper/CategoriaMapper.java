package com.barbearia.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.barbearia.domain.entity.categoria.Categoria;
import com.barbearia.domain.entity.categoria.CategoriaId;
import com.barbearia.infrastructure.entity.CategoriaEntity;

@Component
public class CategoriaMapper {

	
	public CategoriaEntity toEntity (Categoria obj) {
		
		CategoriaEntity entity = new CategoriaEntity();
		
		entity.setId(obj.getId().valor());
		entity.setNome(obj.getNome());

		
		return entity;
	}
	
	public Categoria toDomain(CategoriaEntity entity) {
		
		return new Categoria(new CategoriaId(
							entity.getId())
							,entity.getNome());
	}
}
