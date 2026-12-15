package com.exemple.companie.event;

// Un anunț: "s-a întâmplat ceva". Spune ce s-a întâmplat (timpul trecut), nu ce să se facă.
public interface DomainEvent {

    // Numele subiectului (topic-ul Kafka, când vom folosi Kafka).
    String topic();
}
