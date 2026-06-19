package com.Unir.RelatosdePapel.Comms.websocket.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class SupportResponseService {

    private final ChatClient chatClient;

    public SupportResponseService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String generateResponse(String clientMessage) {
        return chatClient.prompt()
                .system("Eres un agente que da soporte para la venta de libros de la libreria relatos de papel")
                .user("Genera una respuesta para el siguiente mensaje: " + clientMessage)
                .call()
                .content();
    }
}
