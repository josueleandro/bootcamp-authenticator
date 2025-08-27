package com.authservice.authservice.domain.service;

//import com.authservice.authservice.domain.model.Role;
import com.authservice.authservice.domain.model.User;
import com.authservice.authservice.domain.port.in.RegisterUserUseCase;
import com.authservice.authservice.domain.port.out.PasswordHasherPort;
import com.authservice.authservice.domain.port.out.UserRepositoryPort;
import reactor.core.publisher.Mono;

import java.time.Instant;
//import java.util.Set;
import java.util.UUID;

public class RegisterUserService implements RegisterUserUseCase {

    private final UserRepositoryPort userRepository;
    private final PasswordHasherPort passwordHasher;

    public RegisterUserService(UserRepositoryPort userRepository, PasswordHasherPort passwordHasher) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
    }

    @Override
    public Mono<User> registerUser(String firstName, String lastName, String email, String password, Double baseSalary) {
        return userRepository.existsByEmail(email)
                .flatMap(exists -> exists ? Mono.error(new IllegalArgumentException("Email ya registrado"))
                        : passwordHasher.hash(password))
                //.map(hash -> new User(UUID.randomUUID().toString(), email, hash, Set.of(Role.USER), Instant.now()))
                .map(hash -> new User(
                        UUID.randomUUID().toString(),
                        firstName,
                        lastName,
                        email,
                        hash.toString(),
                        baseSalary,
                        //Set.of(Role.USER),
                        Instant.now()
                ))
                .flatMap(userRepository::save);
                /*.flatMap(u -> Mono.zip(tokens.generateAccessToken(u), tokens.generateRefreshToken(u))
                        .map(tuple -> new AuthTokens(tuple.getT1(), tuple.getT2())));*/
                /*.flatMap(exists -> {
                    if (exists) return Mono.error(new IllegalArgumentException("El email ya está registrado"));
                    return passwordHasher.hash(password);
                })
                .map(hash -> new User(
                        UUID.randomUUID().toString(),
                        firstName,
                        lastName,
                        email,
                        hash.toString(),
                        baseSalary,
                        //Set.of(Role.USER),
                        Instant.now()
                ))
                .flatMap(userRepository::save);*/
    }
}
