package me.nick;

import org.springframework.core.Ordered;
import org.springframework.web.server.ServerWebExchange;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

/**
 * 大都督周瑜
 * 微信ID: dadudu6789
 * 专注帮助程序员提升技术实力，升职涨薪，面试跳槽
 */
public class Route implements Ordered {

    private String id;

    private URI uri;

    private int order;

    private Predicate<ServerWebExchange> predicate;

    private List<GatewayFilter> gatewayFilters;

    private Map<String, Object> metadata;

    @Override
    public int getOrder() {
        return order;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public URI getUri() {
        return uri;
    }

    public void setUri(URI uri) {
        this.uri = uri;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public Predicate<ServerWebExchange> getPredicate() {
        return predicate;
    }

    public void setPredicate(Predicate<ServerWebExchange> predicate) {
        this.predicate = predicate;
    }

    public List<GatewayFilter> getGatewayFilters() {
        return gatewayFilters;
    }

    public void setGatewayFilters(List<GatewayFilter> gatewayFilters) {
        this.gatewayFilters = gatewayFilters;
    }

    public Map<String, Object> getMetadata() {
        return metadata;
    }

    public void setMetadata(Map<String, Object> metadata) {
        this.metadata = metadata;
    }
}
