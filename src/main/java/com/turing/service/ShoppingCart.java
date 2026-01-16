package com.turing.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import lombok.extern.slf4j.Slf4j;

@Component
@SessionScope
@Slf4j
public class ShoppingCart {	




	List<String> items = new ArrayList<>();
	public ShoppingCart() {
		log.info("Shopping Cart create " + this);
	}
	
	public void addItem(String item) {
		log.info(item + " Added");
		this.items.add(item);
	}
	
	public int itemNo() {
		log.info("Toalt Items " + items.size());
		return items.size();
	}
	
	
}








