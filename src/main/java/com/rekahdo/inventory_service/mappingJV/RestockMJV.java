package com.rekahdo.inventory_service.mappingJV;

import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;
import org.springframework.stereotype.Component;

@Component
public final class RestockMJV extends MJV{

	public RestockMJV() {
		LIST_FILTER = new SimpleFilterProvider()
				.addFilter("restockDtoFilter",
						SimpleBeanPropertyFilter.filterOutAllExcept("id", "productId", "supplierId", "restockStatus", "_links"));

		SELF = new SimpleFilterProvider()
				.addFilter("restockDtoFilter", SimpleBeanPropertyFilter.serializeAll());
	}

}
