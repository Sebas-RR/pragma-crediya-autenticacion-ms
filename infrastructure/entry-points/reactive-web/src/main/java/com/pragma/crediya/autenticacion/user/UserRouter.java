package com.pragma.crediya.autenticacion.user;

import io.swagger.v3.oas.annotations.Operation;
import org.springdoc.core.annotations.RouterOperation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.POST;

@Configuration
public class UserRouter {

    @Bean
    @RouterOperation(
            path = "/api/v1/usuarios",
            produces = { "application/json" },
            method = RequestMethod.POST,
            beanClass = UserHandler.class,
            beanMethod = "register",
            operation = @Operation(
                    operationId = "registerUser",
                    summary = "Registro de usuario",
                    tags = { "Usuarios" }
            )
    )
    public RouterFunction<ServerResponse> userRoutes(UserHandler handler) {
        return RouterFunctions
                .route(POST("/api/v1/usuarios"), handler::register);
    }
}
