package com.vcube.nakurijobportal.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

	@ExceptionHandler(DuplicateApplicationException.class)
	public ResponseEntity<?> handleDupicate(DuplicateApplicationException ex){
		return ResponseEntity.badRequest().body(ex.getMessage());
	}
}
