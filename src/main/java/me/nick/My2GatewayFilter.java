package me.nick;

import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

public class My2GatewayFilter implements GatewayFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        System.out.println("My Gateway Filter 2");
        return chain.filter(exchange);
    }

}
