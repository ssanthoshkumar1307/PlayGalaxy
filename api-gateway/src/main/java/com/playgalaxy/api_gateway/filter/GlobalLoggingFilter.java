package com.playgalaxy.api_gateway.filter;

import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import reactor.core.publisher.Mono;

@Component
public class GlobalLoggingFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {

        long startTime = System.currentTimeMillis();

        String method = exchange.getRequest().getMethod().toString();
        String path = exchange.getRequest().getURI().getPath();

        System.out.println("========== INCOMING REQUEST ==========");
        System.out.println("Method: " + method);
        System.out.println("Path: " + path);

        return chain.filter(exchange).then(
                Mono.fromRunnable(() -> {

                    long timeTaken = System.currentTimeMillis() - startTime;

                    int statusCode = exchange.getResponse()
                            .getStatusCode() != null
                            ? exchange.getResponse().getStatusCode().value()
                            : 0;

                    System.out.println("========== RESPONSE ==========");
                    System.out.println("Status: " + statusCode);
                    System.out.println("Processing Time: " + timeTaken + " ms");
                    System.out.println("====================================");

                })
        );
    }

    @Override
    public int getOrder() {
        return -1;
    }
}