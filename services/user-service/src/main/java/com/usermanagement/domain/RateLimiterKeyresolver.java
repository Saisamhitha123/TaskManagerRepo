package com.usermanagement.domain;

import org.springframework.context.annotation.Bean;

public class RateLimiterKeyresolver {

    @Bean
    public KeyResolver userKeyResolver() {
        return exchange ->
                Mono.just(exchange.getRequest().getRemoteAddress()
                        .getAddress()
                        .getHostAddress());
    }
}
