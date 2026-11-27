package com.barbearia.domain.entity.categoria;

public interface CategoriaRepository {

	
	Categoria findById(CategoriaId id);
	
	Categoria findAll();
	
	Categoria salvar(Categoria categoria);
	
	Categoria update (CategoriaId id, Categoria obj);
	
	void remove (CategoriaId id);
}
