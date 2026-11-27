package com.barbearia.infrastructure.mapper;

import org.springframework.stereotype.Component;

import com.barbearia.domain.entity.categoria.Categoria;
import com.barbearia.domain.entity.categoria.CategoriaId;
import com.barbearia.domain.entity.produto.Produto;
import com.barbearia.domain.entity.produto.ProdutoId;
import com.barbearia.infrastructure.entity.CategoriaEntity;
import com.barbearia.infrastructure.entity.ProdutoEntity;

@Component
public class ProdutoMapper {
	
	
	public ProdutoEntity toEntity(Produto obj , CategoriaEntity categoria) {
		
		ProdutoEntity entity = new ProdutoEntity();
		
		entity.setId(obj.getId().valor());
		entity.setNome(obj.getNome());
		entity.setValor(obj.getValor());
		entity.setQuantidade(obj.getQuantidade());
		entity.setCategoriaEntity(categoria);
		
		return entity;
		
	}
	
	public  Produto toDomain(ProdutoEntity entity) {
		
		
		return new Produto(new ProdutoId(entity.getId())
				,entity.getNome()
				,entity.getValor()
				,entity.getQuantidade()
				,new CategoriaId(entity.getCategoriaEntity().getId()));

	}

}
