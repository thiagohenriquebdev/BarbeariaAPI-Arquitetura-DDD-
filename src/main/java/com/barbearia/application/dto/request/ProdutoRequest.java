package com.barbearia.application.dto.request;

import java.util.UUID;

public record ProdutoRequest(String nome,
							 double valor,
							 int quantidade,
							 UUID categoriaId) {

}
