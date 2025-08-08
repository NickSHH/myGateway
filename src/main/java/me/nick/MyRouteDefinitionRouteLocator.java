package me.nick;

import java.net.URI;
import java.net.URISyntaxException;

import reactor.core.publisher.Flux;

public class MyRouteDefinitionRouteLocator implements RouteLocator {
    @Override
    public Flux<Route> getRoutes() {
 
        Route route1 = new Route();
        route1.setId("user_route");
        try {
            //TODO need get from configuration file
            route1.setUri(new URI("lb://user"));
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
        route1.setPredicate(new MyGatewayPredicate());
 
        return Flux.just(route1);
    }
}
