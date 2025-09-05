package com.api.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApiGatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()

                // Matches Service
                .route("matches-service", r -> r.path("/matches/**")
                        .uri("lb://matches-service"))

                // Teams Service
                .route("teams-service", r -> r.path("/teams/**")
                        .uri("lb://teams-service"))

                // Players Service
                .route("players-service", r -> r.path("/players/**")
                        .uri("lb://players-service"))

                // Tournament Service
                .route("tournament-service", r -> r.path("/tournament/**")
                        .uri("lb://tournament-service"))

                // Tickets Service
                .route("tickets-service", r -> r.path("/tickets/**")
                        .uri("lb://tickets-service"))

                // Login Service
                .route("login-service", r -> r.path("/auth/**")
                        .uri("lb://login-service"))

                .build();
    }
}
