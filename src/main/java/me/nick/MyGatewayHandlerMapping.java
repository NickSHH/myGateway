package me.nick;

import org.springframework.core.Ordered;
import org.springframework.web.reactive.HandlerMapping;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebHandler;

import reactor.core.publisher.Mono;

public class MyGatewayHandlerMapping implements HandlerMapping, Ordered {

    private WebHandler webHandler;
    private RouteLocator routeLocator;

    public MyGatewayHandlerMapping(WebHandler webHandler, RouteLocator routeLocator) {
        this.webHandler = webHandler;
        this.routeLocator = routeLocator;
    }

    @Override
    public Mono<Object> getHandler(ServerWebExchange exchange) {
        return routeLocator
                .getRoutes()
                .filter(route -> route.getPredicate().test(exchange))
                .next().map(route -> {
                    exchange.getAttributes().put("gatewayRoute", route);
                    return route;
                })
                .then(Mono.just(webHandler));
    }

    @Override
    public int getOrder() {
        return -3;
    }

}
