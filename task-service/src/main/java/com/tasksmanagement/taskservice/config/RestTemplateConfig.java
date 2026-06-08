package com.tasksmanagement.taskservice.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

/**
 * Wires up a RestTemplate bean with sensible connection and read
 * timeouts. Used by UserServiceClient when calling User Service
 * over HTTP.
 */
@Configuration
public class RestTemplateConfig {

    @Value("${user-service.connect-timeout:2000}")
    private int connectTimeout;

    @Value("${user-service.read-timeout:4000}")
    private int readTimeout;

    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder
                .setConnectTimeout(Duration.ofMillis(connectTimeout))
                .setReadTimeout(Duration.ofMillis(readTimeout))
                .build();
    }
}
