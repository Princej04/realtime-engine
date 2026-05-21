package com.prince.realtime_engine;

import org.springframework.data.redis.core.ReactiveStringRedisTemplate;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.socket.WebSocketHandler;
import org.springframework.web.reactive.socket.WebSocketSession;
import reactor.core.publisher.Mono;

@Component
public class ChatWebSocketHandler implements WebSocketHandler {

    // This is our connection to the Upstash Cloud
    private final ReactiveStringRedisTemplate redisTemplate;
    private final ChannelTopic chatTopic = new ChannelTopic("global-chat-room");

    public ChatWebSocketHandler(ReactiveStringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    @Override
    public Mono<Void> handle(WebSocketSession session) {
        String userId = "User_" + session.getId().substring(0, 4);

        // Announce to the whole Redis cluster that someone joined
        redisTemplate.convertAndSend(chatTopic.getTopic(), "👋 " + userId + " joined!").subscribe();

        // Pipeline 1: Listen to the user typing -> Publish directly to Redis
        Mono<Void> inputPipeline = session.receive()
                .map(msg -> msg.getPayloadAsText())
                .flatMap(text -> redisTemplate.convertAndSend(chatTopic.getTopic(), userId + ": " + text))
                .then();

        // Pipeline 2: Listen to Redis -> Push down to the user's browser
        Mono<Void> outputPipeline = session.send(
                redisTemplate.listenTo(chatTopic)
                        .map(redisMessage -> session.textMessage(redisMessage.getMessage()))
        );

        return Mono.zip(inputPipeline, outputPipeline).then();
    }
}