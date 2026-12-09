package com.barbearia.application.usecase.produto;

import org.springframework.stereotype.Service;

import com.barbearia.domain.model.produto.ProdutoId;
import com.barbearia.domain.repository.ProdutoRepository;

import jakarta.transaction.Transactional;

@Service
public class RemoverProduto {

	
	private final ProdutoRepository produtoRepository;

	public RemoverProduto(ProdutoRepository produtoRepository) {
		super();
		this.produtoRepository = produtoRepository;
	}
	
	@Transactional
	public void remover(ProdutoId id) {
		produtoRepository.remove(id);
	}
}
