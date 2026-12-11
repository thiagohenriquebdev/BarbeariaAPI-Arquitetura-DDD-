package com.barbearia.application.dto.request;

import java.util.UUID;

public record CadastrarProdutoRequest(String nome,
							 double valor,
							 int quantidade,
							 UUID categoriaId) {

}
