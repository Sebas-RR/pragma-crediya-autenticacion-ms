package com.pragma.crediya.autenticacion.model.user.gateways;

import com.pragma.crediya.autenticacion.model.user.User;
import reactor.core.publisher.Mono;

public interface UserGateway {
    Mono<User> save(User user);
    Mono<Boolean> existsByEmail(String email);
    // agrega los que necesites (findById, findByDocument, etc.)
}
