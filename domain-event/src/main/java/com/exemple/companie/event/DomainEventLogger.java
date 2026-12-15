package com.exemple.companie.event;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

// Un "ascultător" simplu, ca să VEZI evenimentele în consolă. Altcineva (alt serviciu) ar putea asculta la fel.
@Component
public class DomainEventLogger {

    private static final Logger log = LoggerFactory.getLogger(DomainEventLogger.class);

    @EventListener
    public void on(DomainEvent event) {
        log.info("Domain event [{}]: {}", event.topic(), event);
    }
}
