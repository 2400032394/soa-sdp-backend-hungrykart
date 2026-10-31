package com.klef.soa.sdp.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;

import jakarta.annotation.PostConstruct;

@Component
public class CircuitBreakerLogger {

    private static final Logger log =
            LoggerFactory.getLogger(CircuitBreakerLogger.class);

    private final CircuitBreakerRegistry registry;

    public CircuitBreakerLogger(CircuitBreakerRegistry registry) {
        this.registry = registry;
    }

    @PostConstruct
    public void registerEvents() {

    	registry.getEventPublisher()
        .onEntryAdded(event ->
                registerCircuitBreaker(event.getAddedEntry()));
        registry.getAllCircuitBreakers()
                .forEach(this::registerCircuitBreaker);
    }

    private void registerCircuitBreaker(CircuitBreaker circuitBreaker) {

        circuitBreaker.getEventPublisher()
                .onStateTransition(event ->
                        log.info("CIRCUIT BREAKER [{}] STATE: {}",
                                circuitBreaker.getName(),
                                event.getStateTransition()));

        circuitBreaker.getEventPublisher()
                .onCallNotPermitted(event ->
                        log.warn("CIRCUIT BREAKER [{}]: CALL NOT PERMITTED",
                                circuitBreaker.getName()));

        circuitBreaker.getEventPublisher()
                .onError(event ->
                        log.error("CIRCUIT BREAKER [{}]: REQUEST FAILED - {}",
                                circuitBreaker.getName(),
                                event.getThrowable().getMessage()));
    }
}