package com.psb.phoneshopV1.entity.exception;

import org.springframework.http.HttpStatus;

@SuppressWarnings("serial")
public class ResourceNotFoundException extends ApiException{

	public ResourceNotFoundException(String message, Integer id) {
		super(HttpStatus.NOT_FOUND, String.format("%s with id %d not found.", message, id));
	}

}
