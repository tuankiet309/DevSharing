# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Layout
Spring Boot 4.2 / Spring Cloud microservices, Java 17. There is **no root build** — each service is an independent Maven project with its own `mvnw`. Run commands inside the service folder (e.g. `cd credit-service && ./mvnw test`; on Windows `mvnw.cmd`).

Only `credit-service/` and `identity-service/` are git repos; the root and other services are not versioned.

## Services and ports
| Service | Port | Role |
|---|---|---|
| discovery-server | 8761 | Eureka registry |
| api-gateway | 8888 | Spring Cloud Gateway (WebFlux); routes currently commented out in `application.yaml` |
| identity-service | 8001 | OAuth2 Authorization Server; JPA + MySQL `localhost:3306/identity_service` (root/root) |
| credit-service | 8002 | OAuth2 resource server, JWT issuer = `http://localhost:8001` |

Start order: discovery-server → identity-service (MySQL must be running) → other services → api-gateway.

New services should follow the same pattern: `application.yaml` (not `.properties`), Eureka client with `defaultZone: http://localhost:8761/eureka/` and `prefer-ip-address: true`, and JWT issuer pointing at identity-service.

## API docs
`api-docs/docker-compose.yml` runs Swagger UI on port 8080, aggregating each service's `/v3/api-docs`. Add new services to its `URLS` list (the existing entry labeled "Order service" actually points at credit-service on 8002).
