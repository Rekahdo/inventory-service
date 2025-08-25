package com.rekahdo.inventory_service.dtos.paginations;

import com.rekahdo.inventory_service.dtos.entities.InventoryDto;
import com.rekahdo.inventory_service.entities.Inventory;

public final class InventoryPageRequestDto extends PageRequestDto<Inventory, InventoryDto>{

	public InventoryPageRequestDto() {
		setSize(10);
	}

}