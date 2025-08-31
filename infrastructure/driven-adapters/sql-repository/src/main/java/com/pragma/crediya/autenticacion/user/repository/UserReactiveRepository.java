package com.pragma.crediya.autenticacion.user.repository;

import com.pragma.crediya.autenticacion.user.entity.UserEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

public interface UserReactiveRepository extends R2dbcRepository<UserEntity, Long> {
    Mono<Boolean> existsByEmail(String email);
}
