package com.rekahdo.inventory_service.controllers;

import com.rekahdo.inventory_service.dtos.request.BargainRequest;
import com.rekahdo.inventory_service.dtos.paginations.RestockPageRequestDto;
import com.rekahdo.inventory_service.dtos.request.RestockRequest;
import com.rekahdo.inventory_service.enums.RestockStatus;
import com.rekahdo.inventory_service.services.RestockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/restocks")
@RequiredArgsConstructor
public class RestockController {

	private final RestockService service;

	@PostMapping(path = "", consumes = MediaType.APPLICATION_JSON_VALUE)
	@ResponseStatus(HttpStatus.OK)
	public void addRestock(@Valid @RequestBody RestockRequest request){
		service.addRestock(request);
	}

	@GetMapping("")
	@ResponseStatus(HttpStatus.OK)
	public MappingJacksonValue getRestocks(@ModelAttribute RestockPageRequestDto request){
		return service.getRestocks(request);
	}

	@GetMapping("/{restockId}")
	@ResponseStatus(HttpStatus.OK)
	public MappingJacksonValue getRestock(@PathVariable Long restockId){
		return service.getRestock(restockId);
	}

	@DeleteMapping("")
	@ResponseStatus(HttpStatus.OK)
	public void deleteRestocks(@RequestBody List<Long> restockIds){
		service.deleteRestocks(restockIds);
	}

	@DeleteMapping("/{restockId}")
	@ResponseStatus(HttpStatus.OK)
	public void deleteRestock(@PathVariable Long restockId){
		service.deleteRestock(restockId);
	}

	@PatchMapping("/{restockId}/bargain")
	@ResponseStatus(HttpStatus.OK)
	public void bargain(@PathVariable Long restockId, @Valid @RequestBody BargainRequest bargainRequest){
		service.bargain(restockId, bargainRequest);
	}

	@PatchMapping("/{restockId}/update")
	@ResponseStatus(HttpStatus.OK)
	public void updateRestockStatus(@PathVariable Long restockId, @RequestParam RestockStatus restockStatus){
		service.updateRestockStatus(restockId, restockStatus);
	}

}
