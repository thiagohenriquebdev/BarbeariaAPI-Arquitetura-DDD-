package com.barbearia.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.request.ProdutoRequest;
import com.barbearia.application.dto.response.ProdutoResponse;
import com.barbearia.domain.entity.categoria.CategoriaId;
import com.barbearia.domain.entity.produto.Produto;
import com.barbearia.domain.entity.produto.ProdutoId;
import com.barbearia.domain.entity.produto.ProdutoRepository;
import com.barbearia.domain.exception.ProdutoException;

@Service
public class ProdutoService {

	private final ProdutoRepository repository;

	public ProdutoService(ProdutoRepository repository) {
		super();
		this.repository = repository;
	}
	
	public List<ProdutoResponse> findAll() {
		return repository.findAll()
				.stream()
				.map(ProdutoResponse::from)
				.toList();
	}
	
	public Produto findById(ProdutoId id) {
		return repository.findById(id).orElseThrow(()-> new ProdutoException("ID Null"));
	}
	
	public Produto salvar(ProdutoRequest obj) {
		
		 Produto produto =new Produto(obj.nome(),
				 					  obj.valor(),
				 					  obj.quantidade(),
				 					  new CategoriaId(obj.categoriaId()));
		
		 return repository.salvar(produto);
		
	}
	
	public Produto update (ProdutoId id , ProdutoRequest obj) {
		Produto entity = repository.findById(id).orElseThrow(()-> new ProdutoException("ID Null"));
		
		entity.setNome(obj.nome());
		entity.setValor(obj.valor());
		entity.setQuantidade(obj.quantidade());
		return repository.salvar(entity);
	}
	
	public void remover (ProdutoId id) {
		repository.findById(id).orElseThrow(() -> new ProdutoException ("Produto Nao Existente"));
		
		repository.remove(id);
	}
	
	
	
}
