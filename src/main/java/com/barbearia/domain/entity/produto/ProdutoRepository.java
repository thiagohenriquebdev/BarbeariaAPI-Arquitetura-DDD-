package com.barbearia.domain.entity.produto;

import java.util.List;
import java.util.Optional;

public interface ProdutoRepository {

	Optional<Produto> findById(ProdutoId id);
	
	List<Produto> findAll();
	
	Produto salvar(Produto produto);
	
	void remove (ProdutoId id);
	
}
