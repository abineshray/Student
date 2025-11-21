package com.student.globalExceptionHandler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionController {

	@ExceptionHandler
	public ResponseEntity<Object> getAgeException(AgeLessThan18Exception ae){
		return new ResponseEntity<Object> (ae.getMessage(), HttpStatus.ALREADY_REPORTED);
	}
}
