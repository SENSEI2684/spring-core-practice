package com.turing.dto;

public record Products(String name, int quantity) {

	public Products(String name, int quantity){
		this.name = name;
		this.quantity = quantity;
	}
}
