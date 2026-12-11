package com.barbearia.domain.enums;

public enum StatusPagamento {
	
	PENDENTE("Pendente"),
	PAGO("Pago");

	private final String message;

	private StatusPagamento(String message) {
		this.message = message;
	}

	public String getMessage() {
		return message;
	}
	
	
}
