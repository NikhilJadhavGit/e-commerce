package com.nikhil.gateway.security;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Collection;
import java.util.Map;

@Component
public class UserContextFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        return exchange.getPrincipal()
                .cast(JwtAuthenticationToken.class)
                .map(auth -> {
                    Jwt jwt = auth.getToken();

                    String userId = jwt.getSubject(); // sub

                    Map<String, Object> realmAccess =
                            jwt.getClaim("realm_access");

                    String roles = "";

                    if (realmAccess != null && realmAccess.get("roles") != null) {
                        @SuppressWarnings("unchecked")
                        Collection<String> roleList =
                                (Collection<String>) realmAccess.get("roles");
                        roles = String.join(",", roleList);
                    }

                    ServerHttpRequest mutatedRequest = exchange.getRequest()
                            .mutate()
                            .header("X-USER-ID", userId)
                            .header("X-USER-ROLES", roles)
                            .build();

                    return exchange.mutate()
                            .request(mutatedRequest)
                            .build();
                })
                .defaultIfEmpty(exchange)
                .flatMap(chain::filter);
    }

    @Override
    public int getOrder() {
        return -1; // after security, before routing
    }
}

