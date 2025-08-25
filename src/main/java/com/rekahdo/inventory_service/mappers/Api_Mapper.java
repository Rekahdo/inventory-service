package com.rekahdo.inventory_service.mappers;

import com.rekahdo.inventory_service.dtos.entities.EntityDto;
import com.rekahdo.inventory_service.dtos.request.EntityRequest;
import org.mapstruct.*;

import java.util.List;

public interface Api_Mapper<ENTITY, REQUEST extends EntityRequest, DTO extends EntityDto<DTO>> {

	ENTITY toEntity(REQUEST dto);
	DTO toDto(ENTITY entity);
	List<DTO> toDtoList(List<ENTITY> entities);

	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	void updateEntity(REQUEST source, @MappingTarget ENTITY target);

	@BeforeMapping
	default void beforeMappingToDto(@MappingTarget DTO target, ENTITY source){};

	@BeforeMapping
	default void beforeMappingToEntity(@MappingTarget ENTITY target, REQUEST source){};

	@AfterMapping
	default void afterMappingToDto(@MappingTarget DTO target, ENTITY source){};

	@AfterMapping
	default void afterMappingToEntity(@MappingTarget ENTITY target, REQUEST source){};

}
