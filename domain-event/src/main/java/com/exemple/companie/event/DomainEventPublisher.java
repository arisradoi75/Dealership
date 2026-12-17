package com.exemple.companie.event;

// PORT: restul aplicației spune doar "anunță asta". Cine ascultă și pe ce canal nu o interesează.
public interface DomainEventPublisher {

    void publish(DomainEvent event);
}
