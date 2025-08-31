package com.pragma.crediya.autenticacion.user;

import com.pragma.crediya.autenticacion.model.user.User;
import com.pragma.crediya.autenticacion.model.user.gateways.UserGateway;
import com.pragma.crediya.autenticacion.user.mapper.UserDbMapper;
import com.pragma.crediya.autenticacion.user.repository.UserReactiveRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserGatewayAdapter implements UserGateway {

    private final UserReactiveRepository repo;
    private final UserDbMapper mapper;

    @Override
    public Mono<User> save(User user) {
        log.debug("Guardando usuario en BD, email={}", user.getEmail());
        return repo.save(mapper.toEntity(user))
                .map(saved -> {
                    log.debug("📦 Usuario guardado en BD con id={}", saved.getId());
                    return mapper.toDomain(saved);
                });
    }

    @Override
    public Mono<Boolean> existsByEmail(String email) {
        log.debug("Verificando si existe usuario con email={}", email);
        return repo.existsByEmail(email);
    }
}
