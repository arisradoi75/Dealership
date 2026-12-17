package com.exemple.companie.batch;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

// Pornește "ceasul" care declanșează joburile. Se oprește cu app.batch.enabled=false.
@Configuration
@EnableScheduling
@ConditionalOnProperty(name = "app.batch.enabled", havingValue = "true", matchIfMissing = true)
class BatchConfiguration {
}
