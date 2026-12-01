package com.barbearia.application.dto.response;

import java.util.UUID;

import com.barbearia.domain.entity.produto.Produto;

public record ProdutoResponse (String nome,
							   double valor,
							   int quantidade,
							   UUID produtoId,
							   UUID categoriaId){
	
	public static ProdutoResponse from(Produto obj) {
		
		return new ProdutoResponse(obj.getNome()
				,obj.getValor()
				,obj.getQuantidade()
				,obj.getId().valor(),
				obj.getCategoriaId().valor());
	}
}

	
