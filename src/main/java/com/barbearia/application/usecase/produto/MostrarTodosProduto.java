package com.barbearia.application.usecase.produto;

import java.util.List;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.response.ProdutoResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.repository.CategoriaRepository;
import com.barbearia.domain.repository.ProdutoRepository;

@Service
public class MostrarTodosProduto {
	
	private final ProdutoRepository produtoRepository;
	private final CategoriaRepository categoriaRepository;
	
	public MostrarTodosProduto(ProdutoRepository produtoRepository, CategoriaRepository categoriaRepository) {
		super();
		this.produtoRepository = produtoRepository;
		this.categoriaRepository = categoriaRepository;
	}

	public List<ProdutoResponse> findAll() {
		return produtoRepository.findAll()
				.stream()
				.map(produto -> {
					Categoria categoria = categoriaRepository.findById(produto.getCategoriaId())
							.orElseThrow(() -> new ApplicationException("Categoria não encontrada"));
					
					return ProdutoResponse.from(produto, categoria);
				})
				.toList();
				
	}

}
