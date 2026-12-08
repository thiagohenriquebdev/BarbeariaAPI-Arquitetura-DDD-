package com.barbearia.domain.repository;

import com.barbearia.domain.model.atendimento_produto.AtendimentoProduto;
import com.barbearia.domain.model.cliente.Cliente;

public interface AtendimentoProdutoRepository {

	AtendimentoProduto findById();
	AtendimentoProduto salvar(AtendimentoProduto atendimentoProduto);
	AtendimentoProduto findFirstClienteOrderByDesc(Cliente cliente);
}
