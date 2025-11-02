package com.sathya.restapi.RestApis.advice;


import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sathya.restapi.RestApis.Exception.EmployeeNotFoundExcepton;
import com.sathya.restapi.RestApis.model.APIErrorResponse;

@RestControllerAdvice
public class EmployeeControllerAdvice {
	
@ExceptionHandler(EmployeeNotFoundExcepton.class)

public ResponseEntity<APIErrorResponse> handlenotfound(EmployeeNotFoundExcepton ex) 
{
	APIErrorResponse apiErrorResponse = new APIErrorResponse();
	apiErrorResponse.setStatuscode(HttpStatus.NOT_FOUND.value());
	apiErrorResponse.setMessage(ex.getMessage());
	apiErrorResponse.setDateTime(LocalDateTime.now());
	
	return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                     .header("error info","employee not found")
	                     .body(apiErrorResponse);
	
}

}


