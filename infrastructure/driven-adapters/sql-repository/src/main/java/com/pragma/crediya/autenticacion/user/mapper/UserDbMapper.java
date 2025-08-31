package com.pragma.crediya.autenticacion.user.mapper;

import com.pragma.crediya.autenticacion.model.user.User;
import com.pragma.crediya.autenticacion.user.entity.UserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserDbMapper {
    @Mapping(target = "id", ignore = true)
    UserEntity toEntity(User domain);
    @Mapping(target = "id", expression = "java(entity.getId() == null ? null : String.valueOf(entity.getId()))")
    User toDomain(UserEntity entity);
}

