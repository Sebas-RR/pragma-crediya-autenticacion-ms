package com.pragma.crediya.autenticacion.user.mapper;

import com.pragma.crediya.autenticacion.user.dto.RegisterUserReqDTO;
import com.pragma.crediya.autenticacion.user.dto.RegisterUserResDTO;
import com.pragma.crediya.autenticacion.model.user.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserWebMapper {
    User toDomain(RegisterUserReqDTO dto);
    RegisterUserResDTO toResponse(User user);
}
