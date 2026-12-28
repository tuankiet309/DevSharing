
package com.dev.sharing.apigateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {

  @Bean
  public RouteLocator routeLocator(RouteLocatorBuilder builder) {
    return builder.routes()

        // Credit Service
        .route("credit-service",
            r -> r.path("/credit-service/**")
                .filters(f -> f
                    .rewritePath(
                        "/credit-service/(?<segment>.*)",
                        "/${segment}"
                    )
                    .dedupeResponseHeader(
                        "Access-Control-Allow-Credentials Access-Control-Allow-Origin",
                        "RETAIN_FIRST"
                    )
                )
                .uri("lb://credit-service")
        )
        // Identity Service
        .route("identity-service",
            r -> r.path("/identity-service/**")
                .filters(f -> f
                    .rewritePath(
                        "/identity-service/(?<segment>.*)",
                        "/${segment}"
                    )
                    .dedupeResponseHeader(
                        "Access-Control-Allow-Credentials Access-Control-Allow-Origin",
                        "RETAIN_FIRST"
                    )
                )
                .uri("lb://identity-service")
        )
        // Content Service
        .route("content-service",
            r -> r.path("/content-service/**")
                .filters(f -> f
                    .rewritePath(
                        "/content-service/(?<segment>.*)",
                        "/${segment}"
                    )
                    .dedupeResponseHeader(
                        "Access-Control-Allow-Credentials Access-Control-Allow-Origin",
                        "RETAIN_FIRST"
                    )
                )
                .uri("lb://content-service")
        )
        .build();
  }
}
