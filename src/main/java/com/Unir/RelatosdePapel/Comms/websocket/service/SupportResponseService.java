package com.Unir.RelatosdePapel.Comms.websocket.service;

import org.springframework.stereotype.Service;

@Service
public class SupportResponseService {
    public String generateResponse(String clientMessage) {
        // Aquí puedes implementar la lógica para generar una respuesta basada en el mensaje del cliente.
        // Por ejemplo, podrías usar un modelo de lenguaje o una base de datos de respuestas predefinidas.
        return "Respuesta automática a: " + clientMessage;
    }
}
