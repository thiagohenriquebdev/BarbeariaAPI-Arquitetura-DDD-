package com.barbearia.domain.repository;

import java.util.List;
import java.util.Optional;

import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.categoria.CategoriaId;

public interface CategoriaRepository {

	
	Optional<Categoria> findById(CategoriaId id);
	
	List<Categoria> findAll();
	
	Categoria salvar(Categoria categoria);
	
	void excluir(CategoriaId id);
}
