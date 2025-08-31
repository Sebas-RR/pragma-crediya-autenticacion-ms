package com.pragma.crediya.autenticacion.usecase.user;

import com.pragma.crediya.autenticacion.model.user.User;
import com.pragma.crediya.autenticacion.model.user.gateways.UserGateway;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class RegisterUserUseCase {

    private final UserGateway gateway;

    public Mono<User> register(User user) {
        return gateway.existsByEmail(user.getEmail())
                .flatMap(exists -> {
                    if (exists) return Mono.error(new IllegalArgumentException("Email ya registrado"));
                    return gateway.save(user);
                });
    }
}



