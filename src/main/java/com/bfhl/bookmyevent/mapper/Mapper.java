package com.bfhl.bookmyevent.mapper;

public interface Mapper<Entity, Dto> {

    Entity mapToEntity(Dto dto);

    Dto mapToDto(Entity entity);

}
