package com.nikhil.gateway.config;

import io.micrometer.tracing.Tracer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class GatewayConfig {
    private final Tracer tracer;

    //Routes
    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("products-ms", r -> r.path("/api/v1/products/**")
                        .filters(f ->
                                f.requestRateLimiter(rl -> rl
                                                .setRateLimiter(redisRateLimiter())
                                                .setKeyResolver(ipKeyResolver())
                                        )
                                        .retry(retry ->
                                        retry.setRetries(2)
                                        .setMethods(HttpMethod.GET)
                                        .setStatuses(HttpStatus.INTERNAL_SERVER_ERROR,
                                                HttpStatus.BAD_GATEWAY,
                                                HttpStatus.SERVICE_UNAVAILABLE)
                                        .setBackoff(Duration.ofMillis(200),
                                                Duration.ofSeconds(2),
                                                2,
                                                false)
                                ).circuitBreaker(c ->
                                                                c.setName("products-circuit-breaker")
                                                                .setFallbackUri("forward:/fallback/products")))
                        .uri("lb://PRODUCT-MS"))
                .route("cart-ms", r -> r.path("/api/v1/cart/**")
                        .filters(f ->
                                f.requestRateLimiter(rl -> rl
                                                .setRateLimiter(redisRateLimiter())
                                                .setKeyResolver(ipKeyResolver())
                                        )
                                        .retry(retry ->
                                                retry.setRetries(2)
                                                        .setMethods(HttpMethod.GET)
                                                        .setStatuses(HttpStatus.INTERNAL_SERVER_ERROR,
                                                                HttpStatus.BAD_GATEWAY,
                                                                HttpStatus.SERVICE_UNAVAILABLE)
                                                        .setBackoff(Duration.ofMillis(200),
                                                                Duration.ofSeconds(2),
                                                                2,
                                                                false)
                                        ).circuitBreaker(c ->
                                                c.setName("cart-circuit-breaker")
                                                        .setFallbackUri("forward:/fallback/cart")))
                        .uri("lb://CART-MS"))
                .route("order-ms", r -> r.path("/api/v1/order/**")
                        .filters(f ->
                                f.requestRateLimiter(rl -> rl
                                                .setRateLimiter(redisRateLimiter())
                                                .setKeyResolver(ipKeyResolver())
                                        )
                                        .retry(retry ->
                                                retry.setRetries(2)
                                                        .setMethods(HttpMethod.GET)
                                                        .setStatuses(HttpStatus.INTERNAL_SERVER_ERROR,
                                                                HttpStatus.BAD_GATEWAY,
                                                                HttpStatus.SERVICE_UNAVAILABLE)
                                                        .setBackoff(Duration.ofMillis(200),
                                                                Duration.ofSeconds(2),
                                                                2,
                                                                false)
                                        ).circuitBreaker(c ->
                                                c.setName("order-circuit-breaker")
                                                        .setFallbackUri("forward:/fallback/order")))
                        .uri("lb://ORDER-MS"))
                .build();
    }

    //Key resolver
    @Bean
    public KeyResolver ipKeyResolver() {
        return exchange ->
                Mono.just(
                        exchange.getRequest()
                                .getRemoteAddress()
                                .getAddress()
                                .getHostAddress()
                );
    }

    //Redis rate limiter
    @Bean
    public RedisRateLimiter redisRateLimiter() {
        return new RedisRateLimiter(5, 10);
    }
}
