package com.authservice.authservice.infrastructure.adapter.out.persistence.r2dbc;

//import com.authservice.authservice.domain.model.Role;
import com.authservice.authservice.domain.model.User;
import com.authservice.authservice.domain.port.out.UserRepositoryPort;
import reactor.core.publisher.Mono;

import java.util.Set;
import java.util.stream.Collectors;

public class UserRepositoryAdapter implements UserRepositoryPort {

    private final SpringUserRepository repository;

    public UserRepositoryAdapter(SpringUserRepository repository) {
        this.repository = repository;
    }

    private static User toDomain(UserEntity entity) {
        //Set<Role> roles = entity.roles.stream().map(Role::valueOf).collect(Collectors.toSet());
        return new User(
                entity.id,
                entity.firstName,
                entity.lastName,
                entity.email,
                entity.passwordHash,
                entity.baseSalary,
                //roles,
                entity.createdAt
        );
    }

    private static UserEntity toEntity(User user) {
        UserEntity e = new UserEntity();
        e.id = user.getId();
        e.firstName = user.getFirstName();
        e.lastName = user.getLastName();
        e.email = user.getEmail();
        e.passwordHash = user.getPasswordHash();
        e.baseSalary = user.getBaseSalary();
        //e.roles = user.getRoles().stream().map(Enum::name).collect(Collectors.toSet());
        e.createdAt = user.getCreatedAt();
        return e;
    }

    @Override
    public Mono<User> findByEmail(String email) {
        return repository.findByEmail(email).map(UserRepositoryAdapter::toDomain);
    }

    @Override
    public Mono<Boolean> existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    @Override
    public Mono<User> save(User user) {
        return repository.save(toEntity(user)).map(UserRepositoryAdapter::toDomain);
    }
}

