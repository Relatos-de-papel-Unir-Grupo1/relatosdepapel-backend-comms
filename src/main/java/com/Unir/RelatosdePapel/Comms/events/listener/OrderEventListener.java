package com.Unir.RelatosdePapel.Comms.events.listener;

import com.Unir.RelatosdePapel.Comms.events.model.OrderCreatedEvent;
import com.Unir.RelatosdePapel.Comms.events.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventListener {

    private final EmailService emailService;

    @RabbitListener(queues = "${rabbitmq.queue.mails.order-created}")
    public void handleOrderCreatedEvent(OrderCreatedEvent event) {
        try {
            log.info("Recibido evento de pedido creado: {} - EventId: {}",
                    event.getBody().getOrderNumber(),
                    event.getHeader().getEventId());

            // Enviar notificación por correo
            emailService.sendOrderCreatedNotification(event);

            log.info("Evento procesado exitosamente para el pedido: {}",
                    event.getBody().getOrderNumber());
        } catch (Exception e) {
            log.error("Error al procesar evento de pedido creado: {} - EventId: {}",
                    event.getBody().getOrderNumber(),
                    event.getHeader().getEventId(), e);
            // Aquí podrías implementar lógica de retry o dead letter queue
            throw e; // Re-lanzar para que RabbitMQ pueda manejar el retry
        }
    }
}
