package com.barbearia.domain.entity.categoria;

import java.util.List;
import java.util.Optional;

public interface CategoriaRepository {

	
	Optional<Categoria> findById(CategoriaId id);
	
	List<Categoria> findAll();
	
	Categoria insert(Categoria categoria);
	
	void remove (CategoriaId id);
}
