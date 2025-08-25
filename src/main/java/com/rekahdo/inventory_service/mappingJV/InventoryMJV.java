package com.rekahdo.inventory_service.mappingJV;

import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;
import org.springframework.stereotype.Component;

@Component
public final class InventoryMJV extends MJV{

	public InventoryMJV() {
		LIST_FILTER = new SimpleFilterProvider()
				.addFilter("inventoryDtoFilter",
						SimpleBeanPropertyFilter.filterOutAllExcept("id", "productId", "price", "quantityOnHand", "_links"));

		SELF = new SimpleFilterProvider()
				.addFilter("inventoryDtoFilter", SimpleBeanPropertyFilter.serializeAll());
	}

}
