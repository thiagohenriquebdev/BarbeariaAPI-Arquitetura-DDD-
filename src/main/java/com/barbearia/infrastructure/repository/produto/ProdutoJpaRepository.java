package com.barbearia.infrastructure.repository.produto;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.barbearia.infrastructure.entity.ProdutoEntity;

public interface ProdutoJpaRepository extends JpaRepository<ProdutoEntity,UUID> {

}
