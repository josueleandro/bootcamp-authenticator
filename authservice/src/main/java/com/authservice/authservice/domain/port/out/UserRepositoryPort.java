package com.authservice.authservice.domain.port.out;

import com.authservice.authservice.domain.model.User;
import reactor.core.publisher.Mono;

public interface UserRepositoryPort {
    Mono<User> findByEmail(String email);
    Mono<Boolean> existsByEmail(String email);
    Mono<User> save(User user);
}
