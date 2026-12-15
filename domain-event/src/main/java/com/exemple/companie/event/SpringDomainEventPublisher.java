package com.exemple.companie.event;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

// Varianta de acum: anunțul circulă doar în interiorul aplicației.
// Când vine Kafka, se scrie o clasă KafkaDomainEventPublisher în locul acesteia; nimic altceva nu se schimbă.
@Component
public class SpringDomainEventPublisher implements DomainEventPublisher {

    private final ApplicationEventPublisher springPublisher;

    public SpringDomainEventPublisher(ApplicationEventPublisher springPublisher) {
        this.springPublisher = springPublisher;
    }

    @Override
    public void publish(DomainEvent event) {
        springPublisher.publishEvent(event);
    }
}
