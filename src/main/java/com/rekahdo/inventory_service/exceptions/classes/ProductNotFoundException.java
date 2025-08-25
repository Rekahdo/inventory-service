package com.rekahdo.inventory_service.exceptions.classes;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Getter
public class ProductNotFoundException extends ResponseStatusException {

	public ProductNotFoundException() {
		super(HttpStatus.NOT_FOUND, "Product not found");
	}

	public ProductNotFoundException(Long id) {
		super(HttpStatus.NOT_FOUND, String.format("Product '%d' not found", id));
	}

	public ProductNotFoundException(String name) {
		super(HttpStatus.NOT_FOUND, String.format("Product '%s' not found", name));
	}
}