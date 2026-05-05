package com.chat.application.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;
//WebSocketMessageBrokerConfigurer : provides a continuous 2 way channel between client and server {real time connections}
//STOMP : organise , structure and manage messages within the connection.

@Configuration
@EnableWebSocketMessageBroker // tells spring boot ,this application will use web sockets to handle messages/communication
//Message broking : routing of the messages is done with the help of broker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
    //adding the endpoint for web socket connection and entertain requests from allowed origin using sock js {also accessible to the ones that dont have web socktes}
        registry.addEndpoint("/chat")
                .setAllowedOrigins("http://localhost:8080")
                .withSockJS();
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
    //set simple message broker
        registry.enableSimpleBroker("/topic");
    // expect message with /app/sendMessage
        registry.setApplicationDestinationPrefixes("/app");
    }
}
