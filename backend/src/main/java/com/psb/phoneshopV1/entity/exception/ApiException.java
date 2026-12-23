package com.psb.phoneshopV1.entity.exception;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;

@SuppressWarnings("serial")
@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
public class ApiException extends RuntimeException {
	
	private HttpStatus status;
	private String message;

}
