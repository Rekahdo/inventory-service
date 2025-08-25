package com.rekahdo.inventory_service.dtos.entities;

import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

@Relation(collectionRelation = "items")
public class EntityDto<T extends EntityDto<T>> extends RepresentationModel<T> {

}