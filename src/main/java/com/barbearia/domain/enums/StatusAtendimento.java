package com.barbearia.domain.enums;

public enum StatusAtendimento {
	
	CANCELADO("Cancelado"), 
	AGUARDANDO_FILA("Aguardando_Fila"),
	ATENDIMENTO_EM_ANDAMENTO("Atendimento_Em_Andamento"),
	ATENDIMENTO_FINALIZADO("Atendimento_Finalizado");
	
	private final String message;

	private StatusAtendimento(String message) {
		this.message = message;
	}

	public String getMessage() {
		return message;
	}
	
	
}
