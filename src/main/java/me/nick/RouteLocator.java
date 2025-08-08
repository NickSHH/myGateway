package me.nick;

import reactor.core.publisher.Flux;

public interface RouteLocator {
 
    Flux<Route> getRoutes() ;
}
