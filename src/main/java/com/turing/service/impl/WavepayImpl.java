package com.turing.service.impl;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import com.turing.service.PaymentService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j

public class WavepayImpl implements PaymentService{

	public WavepayImpl() {
		log.info("WavepayImpl is created");
	}

	@Override
	public String greet() {
		// TODO Auto-generated method stub
		
	String	cla = this.getClass().getName();
		return cla;
	}
}
