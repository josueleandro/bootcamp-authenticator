package com.authservice.authservice.infrastructure.adapter.in.web;

import com.authservice.authservice.domain.port.in.RegisterUserUseCase;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;
import com.acme.authservice.infrastructure.adapter.in.web.dto.RegisterUserRequest;

@Component
public class AuthHandler {
    private final RegisterUserUseCase registerUserUseCase;

    public AuthHandler(RegisterUserUseCase register) {
        this.registerUserUseCase = register;
    }
    public Mono<ServerResponse> registerUser(ServerRequest req) {
        return req.bodyToMono(RegisterUserRequest.class)
                .flatMap(r -> registerUserUseCase.registerUser(
                        r.firstName, r.lastName, r.email, r.password, r.baseSalary
                ))
                .flatMap(u -> ServerResponse.ok().bodyValue(u));
    }
}
