package com.bfhl.bookmyevent.mappers;

public interface Mapper<Entity, Dto> {

    Entity mapToEntity(Dto dto);

    Dto mapToDto(Entity entity);

}
