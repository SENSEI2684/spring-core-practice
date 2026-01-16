package com.turing.common;


import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.turing.controller.api.dto.ApiResponse;
import com.turing.controller.api.dto.SuccessCode;



@Component
public class ApiUtil {
	public <T> ResponseEntity<ApiResponse<T>> buildSuccessResponse(HttpStatus httpStatus,String code, String message, T body)
	{
		ApiResponse<T> response = new ApiResponse<T>(HttpStatus.OK,SuccessCode.SUCCESS.toString(),message, body);
		 return new ResponseEntity<ApiResponse<T>>( response, new HttpHeaders(), response.getStatus());
	}
}