package me.nick;

import java.util.function.Predicate;

import org.springframework.web.server.ServerWebExchange;

public class MyGatewayPredicate implements Predicate<ServerWebExchange> {

    @Override
    public boolean test(ServerWebExchange arg0) {
        return true;
    }

}
