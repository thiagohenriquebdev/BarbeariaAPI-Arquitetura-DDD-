package com.barbearia.domain.repository;

import java.util.List;
import java.util.Optional;

import com.barbearia.domain.model.produto.Produto;
import com.barbearia.domain.model.produto.ProdutoId;

public interface ProdutoRepository {

	Optional<Produto> findById(ProdutoId id);
	
	List<Produto> findAll();
	
	Produto salvar(Produto produto);
	
	void excluir(ProdutoId id);
	
}
