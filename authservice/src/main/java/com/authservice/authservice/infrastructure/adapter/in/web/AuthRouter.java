package com.authservice.authservice.infrastructure.adapter.in.web;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class AuthRouter {
    @Bean
    RouterFunction<ServerResponse> authRoutes(com.authservice.authservice.infrastructure.adapter.in.web.AuthHandler handler) {
        return route(POST("/auth/register"), handler::registerUser);
    }

}
