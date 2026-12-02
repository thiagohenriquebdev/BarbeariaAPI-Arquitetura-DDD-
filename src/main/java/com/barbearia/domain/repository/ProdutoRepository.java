package com.barbearia.domain.repository;

import java.util.List;
import java.util.Optional;

import com.barbearia.domain.entity.produto.Produto;
import com.barbearia.domain.entity.produto.ProdutoId;

public interface ProdutoRepository {

	Optional<Produto> findById(ProdutoId id);
	
	List<Produto> findAll();
	
	Produto salvar(Produto produto);
	
	void remove (ProdutoId id);
	
}
