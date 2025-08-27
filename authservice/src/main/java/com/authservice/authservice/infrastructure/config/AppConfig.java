package com.authservice.authservice.infrastructure.config;

// infrastructure/config/AppConfig.java

import com.authservice.authservice.domain.port.in.*;
import com.authservice.authservice.domain.port.out.*;
import com.authservice.authservice.domain.service.*;
import com.authservice.authservice.infrastructure.adapter.out.persistence.r2dbc.SpringUserRepository;
import com.authservice.authservice.infrastructure.adapter.out.persistence.r2dbc.UserRepositoryAdapter;
//import com.authservice.authservice.infrastructure.adapter.out.security.BCryptPasswordHasherAdapter;
//import com.authservice.authservice.infrastructure.adapter.out.security.JwtTokenProviderAdapter;
import com.authservice.authservice.infrastructure.adapter.out.security.BCryptPasswordHasherAdapter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean UserRepositoryPort userRepositoryPort(SpringUserRepository repo) {
        return new UserRepositoryAdapter(repo);
    }

    @Bean PasswordHasherPort passwordHasherPort() {
        return new BCryptPasswordHasherAdapter();
    }

    /*@Bean TokenProviderPort tokenProviderPort(
            @Value("${security.jwt.secret}") String secret,
            @Value("${security.jwt.access-ttl-seconds:900}") long accessTtl,
            @Value("${security.jwt.refresh-ttl-seconds:2592000}") long refreshTtl) {
        return new JwtTokenProviderAdapter(secret, accessTtl, refreshTtl);
    }*/

    //@Bean RegisterUserUseCase registerUserUseCase(UserRepositoryPort users, PasswordHasherPort hasher, TokenProviderPort tokens) {
    @Bean RegisterUserUseCase registerUserUseCase(UserRepositoryPort users,  PasswordHasherPort hasher) {
        //return new RegisterUserService(users, hasher, tokens);
        return new RegisterUserService(users, hasher);
    }

    /*@Bean AuthenticateUseCase authenticateUseCase(UserRepositoryPort users, PasswordHasherPort hasher, TokenProviderPort tokens) {
        return new AuthenticateService(users, hasher, tokens);
    }

    @Bean RefreshTokenUseCase refreshTokenUseCase(TokenProviderPort tokens, UserRepositoryPort users) {
        return new RefreshTokenService(tokens, users);
    }

    @Bean ValidateTokenQuery validateTokenQuery(TokenProviderPort tokens) {
        return new ValidateTokenService(tokens);
    }*/
}

