package com.playgalaxy.api_gateway.filter;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

import java.util.concurrent.ConcurrentHashMap;

@Component
public class RateLimitingFilter implements GlobalFilter, Ordered {

    private final ConcurrentHashMap<String, RequestCounter> requestMap =
            new ConcurrentHashMap<>();

    private static final int MAX_REQUESTS = 100;
    private static final long TIME_WINDOW = 60 * 1000;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange,
                             GatewayFilterChain chain) {

        String ip = exchange.getRequest()
                .getRemoteAddress()
                .getAddress()
                .getHostAddress();

        long currentTime = System.currentTimeMillis();

        RequestCounter counter = requestMap.computeIfAbsent(
                ip, key -> new RequestCounter(currentTime)
        );

        synchronized (counter) {

            if (currentTime - counter.startTime >= TIME_WINDOW) {
                counter.startTime = currentTime;
                counter.count = 0;
            }

            if (counter.count >= MAX_REQUESTS) {

                exchange.getResponse()
                        .setStatusCode(HttpStatus.TOO_MANY_REQUESTS);

                return exchange.getResponse().setComplete();
            }

            counter.count++;
        }

        return chain.filter(exchange);
    }

    @Override
    public int getOrder() {
        return -1;
    }

    private static class RequestCounter {

        long startTime;
        int count;

        RequestCounter(long startTime) {
            this.startTime = startTime;
            this.count = 0;
        }
    }
}