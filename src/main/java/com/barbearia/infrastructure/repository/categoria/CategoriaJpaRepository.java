package com.barbearia.infrastructure.repository.categoria;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.barbearia.infrastructure.entity.CategoriaEntity;

public interface CategoriaJpaRepository extends JpaRepository<CategoriaEntity,UUID> {

	
}
