package com.rekahdo.inventory_service.controllers;

import com.rekahdo.inventory_service.dtos.paginations.InventoryPageRequestDto;
import com.rekahdo.inventory_service.dtos.request.InventoryRequest;
import com.rekahdo.inventory_service.services.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/inventories")
@RequiredArgsConstructor
public class InventoryController {

	private final InventoryService service;

	@PostMapping(path = "", consumes = MediaType.APPLICATION_JSON_VALUE)
	@ResponseStatus(HttpStatus.OK)
	public void addInventory(@Valid @RequestBody InventoryRequest request){
		service.addInventory(request);
	}

	@GetMapping("")
	@ResponseStatus(HttpStatus.OK)
	public MappingJacksonValue getInventories(@ModelAttribute InventoryPageRequestDto request){
		return service.getInventories(request);
	}

	@GetMapping("/{inventoryId}")
	@ResponseStatus(HttpStatus.OK)
	public MappingJacksonValue getInventory(@PathVariable Long inventoryId){
		return service.getInventory(inventoryId);
	}

	@DeleteMapping("")
	@ResponseStatus(HttpStatus.OK)
	public void deleteInventories(@RequestBody List<Long> inventoryIds){
		service.deleteInventories(inventoryIds);
	}

	@DeleteMapping("/{inventoryId}")
	@ResponseStatus(HttpStatus.OK)
	public void deleteInventory(@PathVariable Long inventoryId){
		service.deleteInventory(inventoryId);
	}

}
