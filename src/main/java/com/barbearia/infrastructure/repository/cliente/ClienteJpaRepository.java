package com.barbearia.infrastructure.repository.cliente;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.barbearia.infrastructure.entity.ClienteEntity;

public interface ClienteJpaRepository extends JpaRepository<ClienteEntity,UUID>{

}
