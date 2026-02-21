package com.pms.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.ems.exception.ProductDoesNotExist;

import io.swagger.v3.oas.annotations.Hidden;

@RestControllerAdvice
@Hidden
public class MyRestControllerAdvice {
	
	@ExceptionHandler(ProductDoesNotExist.class)
	public ResponseEntity<String> exceptionhandler(ProductDoesNotExist e){
		return new ResponseEntity<String>("product with id 103 does not exist",HttpStatus.BAD_REQUEST);
	}

}
