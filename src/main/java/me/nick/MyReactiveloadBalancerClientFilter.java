package me.nick;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.DefaultRequest;
import org.springframework.cloud.client.loadbalancer.LoadBalancerUriTools;
import org.springframework.cloud.client.loadbalancer.RequestData;
import org.springframework.cloud.client.loadbalancer.RequestDataContext;
import org.springframework.cloud.loadbalancer.core.ReactorServiceInstanceLoadBalancer;
import org.springframework.cloud.loadbalancer.support.LoadBalancerClientFactory;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
 
import java.net.URI;

public class MyReactiveloadBalancerClientFilter implements GatewayFilter {


    private LoadBalancerClientFactory loadBalancerClientFactory;

    public MyReactiveloadBalancerClientFilter(LoadBalancerClientFactory loadBalancerClientFactory) {
        this.loadBalancerClientFactory = loadBalancerClientFactory;
    }

     @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
 
        DefaultRequest<RequestDataContext> lbRequest = new DefaultRequest<>(new RequestDataContext(
                new RequestData(exchange.getRequest(), exchange.getAttributes())));
 
        Route gatewayRoute = exchange.getRequiredAttribute("gatewayRoute");
        return loadBalancerClientFactory.getInstance(gatewayRoute.getUri().getHost(), ReactorServiceInstanceLoadBalancer.class).choose(lbRequest).doOnNext(response -> {
            ServiceInstance retrievedInstance = response.getServer();
 
            URI uri = exchange.getRequest().getURI();
 
            URI requestUrl = LoadBalancerUriTools.reconstructURI(retrievedInstance, uri);
 
            exchange.getAttributes().put("gatewayRequestUrl", requestUrl);
        }).then(chain.filter(exchange));
    }

}
