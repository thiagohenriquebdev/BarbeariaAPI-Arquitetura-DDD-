package com.barbearia.application.usecase.produto;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.request.CadastrarProdutoRequest;
import com.barbearia.application.dto.response.ProdutoResponse;
import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.model.categoria.Categoria;
import com.barbearia.domain.model.produto.Produto;
import com.barbearia.domain.model.produto.ProdutoId;
import com.barbearia.domain.repository.CategoriaRepository;
import com.barbearia.domain.repository.ProdutoRepository;

import jakarta.transaction.Transactional;

@Service
public class AlterarProduto {

	private final ProdutoRepository produtoRepository;
	private final CategoriaRepository categoriaRepository;
	
	public AlterarProduto(ProdutoRepository produtoRepository, CategoriaRepository categoriaRepository) {
		super();
		this.produtoRepository = produtoRepository;
		this.categoriaRepository = categoriaRepository;
	}
	
	@Transactional
	public ProdutoResponse update(UUID id, CadastrarProdutoRequest obj) {
		
		Produto produto = produtoRepository.findById(new ProdutoId(id))
				.orElseThrow(() -> new ApplicationException("Produto não encontrado"));
		
		Categoria categoria = categoriaRepository.findById(produto.getCategoriaId())
				.orElseThrow(() -> new ApplicationException("Categoria não encontrada"));
		
		produto.setNome(obj.nome());
		produto.setQuantidade(obj.quantidade());
		produto.setValor(obj.valor());
		
		produtoRepository.salvar(produto);
		
		return ProdutoResponse.from(produto, categoria);
	}
	
}
