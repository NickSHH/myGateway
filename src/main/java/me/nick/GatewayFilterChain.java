package me.nick;

import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

public interface GatewayFilterChain {

	/**
	 * Delegate to the next {@code GatewayFilter} in the chain.
	 * @param exchange the current server exchange
	 * @return {@code Mono<Void>} to indicate when request handling is complete
	 */
	Mono<Void> filter(ServerWebExchange exchange);

}
