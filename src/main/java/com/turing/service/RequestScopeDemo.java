package com.turing.service;


import org.springframework.stereotype.Component;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@org.springframework.web.context.annotation.RequestScope
public class RequestScopeDemo {

	int count;
	
	public RequestScopeDemo() {
	log.info("Request Scope is created");
		// TODO Auto-generated constructor stub
	}
	
	public void api() {
		log.info("API method of RequestScope obj is called " + this );
	}
}
