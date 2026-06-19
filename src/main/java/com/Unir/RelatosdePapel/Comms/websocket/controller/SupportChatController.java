package com.Unir.RelatosdePapel.Comms.websocket.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.Unir.RelatosdePapel.Comms.websocket.model.SupportChatMessage;
import com.Unir.RelatosdePapel.Comms.websocket.service.SupportResponseService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class SupportChatController {
    private final SupportResponseService supportResponseService;
    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/support/message")
    public void handleSupportMessage(SupportChatMessage message) {
        message.setType(SupportChatMessage.MessageType.CLIENT_MESSAGE);
        message.setSender("CLIENT");
        String response = supportResponseService.generateResponse(message.getMessage());
        SupportChatMessage responseMessage = new SupportChatMessage(
            message.getClientId(),
             response,
              SupportChatMessage.MessageType.SUPPORT_RESPONSE,
               "SUPPORT_AGENT");

        messagingTemplate.convertAndSend("/topic/support/" + message.getClientId(), responseMessage);
    }
}
