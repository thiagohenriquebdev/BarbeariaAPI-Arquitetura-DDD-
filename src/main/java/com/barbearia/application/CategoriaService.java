package com.barbearia.application;

import org.springframework.stereotype.Service;

import com.barbearia.domain.entity.categoria.Categoria;
import com.barbearia.domain.entity.categoria.CategoriaId;
import com.barbearia.domain.entity.categoria.CategoriaRepository;

@Service
public class CategoriaService {
	
	
	private final CategoriaRepository repository;

	public CategoriaService(CategoriaRepository repository) {
		super();
		this.repository = repository;
	}
	
	
	public Categoria findAll() {
		return repository.findAll();
	}
	
	public Categoria findById(CategoriaId id) {
		return repository.findById(id);
	}
	
	public Categoria insert(Categoria obj) {
		return repository.salvar(obj);
	}
	
	public Categoria update(CategoriaId id , Categoria obj) {
		Categoria categoria = repository.findById(id);
		
		categoria.setNome(obj.getNome());
		
		return repository.salvar(categoria);
	}
	
	public void remove (CategoriaId id) {
		repository.findById(id);
		
		repository.remove(id);
	}
	
	
	

}
