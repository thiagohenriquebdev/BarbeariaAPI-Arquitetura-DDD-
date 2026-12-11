package com.barbearia.infrastructure.web.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.barbearia.application.exception.ApplicationException;
import com.barbearia.domain.exception.DomainException;
import com.barbearia.infrastructure.exception.InfrastructureException;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

	//400 = erro ao mandar requisicao modelo das entidades
	@ExceptionHandler(DomainException.class)
	public ResponseEntity<String> domainException(DomainException e) {
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(e.getMessage());
	}
	
	//404 = erro a aplicar a logica de usecases
	@ExceptionHandler(ApplicationException.class)
	public ResponseEntity<String> applicationException(ApplicationException e) {
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(e.getMessage());
	}
	
	// 404 = erro ao mandar uma requisicao DataBase
	@ExceptionHandler(InfrastructureException.class)
	public ResponseEntity<String> infrastructureException(InfrastructureException e) {
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(e.getMessage());
	}
	
	// 409 = apagar categoria com produtos , conflito de tabelas 
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<String> dataIntegrityViolationException(DataIntegrityViolationException e) {
		
		e.printStackTrace();
		
		return ResponseEntity.status(HttpStatus.CONFLICT)
				.body("Não e Possivel Concluir a Operação");
	}
	
	// 500 = Erro Inesperado
	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> exception(Exception e) {
		
		e.printStackTrace();
		
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body("Erro interno");
	}


}
