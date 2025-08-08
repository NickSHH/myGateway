package me.nick;

import java.util.List;

import org.springframework.cloud.loadbalancer.support.LoadBalancerClientFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;

@Configuration
public class MyGatewayAutoConfiguration {

    @Bean
    public MyGatewayHandlerMapping myGatewayHandlerMapping(MyWebHandler myWebHandler, RouteLocator routeLocator) {
        return new MyGatewayHandlerMapping(myWebHandler, routeLocator);
    }

    @Bean
    public MyWebHandler myWebHandler(List<GatewayFilter> gatewayFilters) {
        return new MyWebHandler(gatewayFilters);
    }

    @Bean
    @Order(1)
    public My1GatewayFilter my1GatewayFilter() {
        return new My1GatewayFilter();
    }

    @Bean
    @Order(2)
    public My2GatewayFilter my2GatewayFilter() {
        return new My2GatewayFilter();
    }

    @Bean
    @Order(3)
    public MyReactiveloadBalancerClientFilter myReactiveloadBalancerClientFilter(LoadBalancerClientFactory clientFactory) {
        return new MyReactiveloadBalancerClientFilter(clientFactory);
    }

    @Bean
    @Order(4)
    public MyNettyRoutingFilter myNettyRoutingFilter() {
        return new MyNettyRoutingFilter();
    }

    @Bean
    public MyRouteDefinitionRouteLocator myRouteDefinitionRouteLocator() {
        return new MyRouteDefinitionRouteLocator();
    }
}
