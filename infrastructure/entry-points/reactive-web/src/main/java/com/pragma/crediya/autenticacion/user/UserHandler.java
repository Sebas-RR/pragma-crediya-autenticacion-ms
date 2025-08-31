package com.pragma.crediya.autenticacion.user;

import com.pragma.crediya.autenticacion.user.dto.RegisterUserReqDTO;
import com.pragma.crediya.autenticacion.user.mapper.UserWebMapper;
import com.pragma.crediya.autenticacion.usecase.user.RegisterUserUseCase;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.Set;

@Slf4j
@Component
@RequiredArgsConstructor
public class UserHandler {

    private final RegisterUserUseCase registerUserUseCase;
    private final Validator validator;
    private final UserWebMapper webMapper;

    public Mono<ServerResponse> register(ServerRequest request) {
        return request.bodyToMono(RegisterUserReqDTO.class)
                .flatMap(dto -> {
                    log.info("Recibida petición de registro, email={}", dto.getEmail());

                    Set<ConstraintViolation<RegisterUserReqDTO>> violations = validator.validate(dto);
                    if (!violations.isEmpty()) {
                        var errors = violations.stream()
                                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                                .toList();
                        log.warn("Validación fallida para email={}, errores={}", dto.getEmail(), errors);
                        return ServerResponse.badRequest().bodyValue(errors);
                    }

                    var user = webMapper.toDomain(dto);

                    return registerUserUseCase.register(user)
                            .map(webMapper::toResponse)
                            .flatMap(resDto -> {
                                log.info("Usuario registrado exitosamente con email={}", resDto.email());
                                return ServerResponse.status(201).bodyValue(resDto);
                            })
                            .onErrorResume(IllegalArgumentException.class, ex -> {
                                log.warn("Registro rechazado: {}", ex.getMessage());
                                return ServerResponse.badRequest().bodyValue(Map.of("message", ex.getMessage()));
                            })
                            .onErrorResume(Throwable.class, ex -> {
                                log.error("Error inesperado al registrar usuario", ex);
                                return ServerResponse.status(500).bodyValue(Map.of("message", "Error interno"));
                            });
                });
    }
}


