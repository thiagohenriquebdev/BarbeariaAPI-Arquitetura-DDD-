package com.barbearia.domain.repository;

import java.util.List;
import java.util.Optional;

import com.barbearia.domain.entity.categoria.Categoria;
import com.barbearia.domain.entity.categoria.CategoriaId;

public interface CategoriaRepository {

	
	Optional<Categoria> findById(CategoriaId id);
	
	List<Categoria> findAll();
	
	Categoria insert(Categoria categoria);
	
	void remove (CategoriaId id);
}
