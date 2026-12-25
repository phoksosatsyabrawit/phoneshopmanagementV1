package com.psb.phoneshopV1.entity.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalHandleException {

	@ExceptionHandler(ApiException.class)
	public ResponseEntity<?> ApiHandle(ApiException e){
		ErrorResponseException err = new ErrorResponseException(e.getStatus(), e.getMessage());
		return ResponseEntity.status(e.getStatus()).body(err);
	}
}
