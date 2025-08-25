package com.rekahdo.inventory_service.exceptions.classes;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Getter
public class InventoryNotFoundException extends ResponseStatusException {

	public InventoryNotFoundException() {
		super(HttpStatus.NOT_FOUND, "Inventory not found");
	}

	public InventoryNotFoundException(Long id) {
		super(HttpStatus.NOT_FOUND, String.format("Inventory '%d' not found", id));
	}

	public InventoryNotFoundException(String name) {
		super(HttpStatus.NOT_FOUND, String.format("Inventory '%s' not found", name));
	}
}