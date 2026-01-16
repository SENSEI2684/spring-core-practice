package com.turing.service.impl;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import com.turing.service.PaymentService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@Primary
@Lazy
public class KBZpayImpl implements PaymentService{

	
		public KBZpayImpl() {
			log.info("KBZpayImpl is created:");
		}

		@Override
		public String greet() {
			// TODO Auto-generated method stub
			
		String	cla = this.getClass().getName();
			return cla;
		}
}
