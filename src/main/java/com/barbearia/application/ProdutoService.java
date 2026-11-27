package com.barbearia.application;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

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
	
	public List<Produto> findByAll() {
		return repository.findAll();
	}
	
	public Produto findById(ProdutoId id) {
		return repository.findById(id).orElseThrow(()-> new ProdutoException("ID Null"));
	}
	
	public Produto insert(Produto obj) {
		return repository.salvar(obj);
	}
	
	public Produto update (ProdutoId id , Produto obj) {
		Produto entity = repository.findById(id).orElseThrow(()-> new ProdutoException("ID Null"));
		
		entity.setNome(obj.getNome());
		entity.setCategoriaId(obj.getCategoriaId());
		entity.setValor(obj.getValor());
		entity.setQuantidade(obj.getQuantidade());
			
		return repository.salvar(entity);
	}
	
	public void remover (ProdutoId id) {
		repository.findById(id);
		
		repository.remove(id);
	}
	
	
	
}
