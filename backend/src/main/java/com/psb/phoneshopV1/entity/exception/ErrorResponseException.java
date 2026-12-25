package com.psb.phoneshopV1.entity.exception;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class ErrorResponseException {
	private HttpStatus status;
	private String message;
}
