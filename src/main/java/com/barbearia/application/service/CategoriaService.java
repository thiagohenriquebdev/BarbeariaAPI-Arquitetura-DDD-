package com.barbearia.application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.barbearia.application.dto.request.CategoriaRequest;
import com.barbearia.application.dto.response.CategoriaResponse;
import com.barbearia.domain.entity.categoria.Categoria;
import com.barbearia.domain.entity.categoria.CategoriaId;
import com.barbearia.domain.entity.categoria.CategoriaRepository;
import com.barbearia.domain.exception.CategoriaException;

@Service
public class CategoriaService {
	
	
	private final CategoriaRepository repository;

	public CategoriaService(CategoriaRepository repository) {
		super();
		this.repository = repository;
	}
	
	
	public List<CategoriaResponse> findAll() {
		return repository.findAll()
				.stream()
				.map(CategoriaResponse::from)
				.toList();
	}
	
	public Categoria findById(CategoriaId id) {
		return repository.findById(id).orElseThrow(() -> new CategoriaException("ID Null"));
	}
	
	public Categoria insert(CategoriaRequest obj) {
		
		Categoria categoria = new Categoria(obj.nome());
				
		
		return repository.insert(categoria);
	}
	
	public Categoria update(CategoriaId id , CategoriaRequest obj) {
		Categoria categoria = repository.findById(id).orElseThrow(() -> new CategoriaException("ID Null"));
		
		categoria.setNome(obj.nome());
		
		return repository.insert(categoria);
	}
	
	public void remove (CategoriaId id) {
		repository.findById(id).orElseThrow(() -> new CategoriaException ("Categoria Nao Existente"));
		
		repository.remove(id);

	}
	
	
	

}
