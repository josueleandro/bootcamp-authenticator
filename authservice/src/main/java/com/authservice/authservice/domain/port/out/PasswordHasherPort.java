package com.authservice.authservice.domain.port.out;

import reactor.core.publisher.Mono;

public interface PasswordHasherPort {
    Mono<String> hash(String raw);
    Mono<Boolean> matches(String raw, String hash);
}


