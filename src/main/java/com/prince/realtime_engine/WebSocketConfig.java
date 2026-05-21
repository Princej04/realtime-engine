package com.prince.realtime_engine;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.HandlerMapping;
import org.springframework.web.reactive.handler.SimpleUrlHandlerMapping;
import org.springframework.web.reactive.socket.server.support.WebSocketHandlerAdapter;
import java.util.Map;

@Configuration
public class WebSocketConfig {

    @Bean
    public HandlerMapping webSocketMapping(ChatWebSocketHandler handler) {
        // Map the URL "/ws/chat" to our handler
        return new SimpleUrlHandlerMapping(Map.of("/ws/chat", handler), -1);
    }

    @Bean
    public WebSocketHandlerAdapter handlerAdapter() {
        // This translates standard web requests into persistent WebSocket connections
        return new WebSocketHandlerAdapter();
    }
}