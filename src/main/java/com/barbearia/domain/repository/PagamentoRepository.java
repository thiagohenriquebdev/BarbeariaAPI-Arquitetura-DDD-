package com.barbearia.domain.repository;

import com.barbearia.domain.model.pagamento.Pagamento;

public interface PagamentoRepository {

	Pagamento salvar(Pagamento pagamento);
}
