package com.Unir.RelatosdePapel.Comms.events.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderCreatedEvent {
    private EventHeader header;
    private OrderCreatedEventBody body;
}
