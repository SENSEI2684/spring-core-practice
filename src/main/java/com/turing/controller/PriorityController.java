package com.turing.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.turing.service.PaymentService;

import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j

public class PriorityController {

	PaymentService pService;
	
	public PriorityController() {
		log.info("PriorityController is Created by Constructor");
		// TODO Auto-generated constructor stub
	}
	
	@Autowired
	@Qualifier("wavepayImpl")
	
	public void getPayment(PaymentService pService) {
		this.pService = pService;
		log.info(pService.getClass().getName() + " Is called from Controller");
	}
	
	@Value("${catalog.name}")
	String cat;
	
	@GetMapping("/who")
	
	public String call() {
	log.info(this.pService.greet());
	log.info(this.cat);
	return "call";
	}
	
}
