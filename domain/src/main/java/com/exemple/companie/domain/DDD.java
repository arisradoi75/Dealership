package com.exemple.companie.domain;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Etichete ("markere") pentru conceptele DDD. Nu schimbă comportamentul clasei prin ele însele:
// spun cititorului (și uneltelor) ce ROL are clasa. Sunt Java pur, deci domain rămâne fără Spring.
// Folosire: @DDD.Aggregate, @DDD.ValueObject etc.
public final class DDD {

    private DDD() {
    }

    // Rădăcina unui agregat: singura "ușă" prin care se modifică grupul de date.
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    public @interface Aggregate {
    }

    // Valoare fără identitate proprie (egală cu alta dacă are aceleași valori), validată la creare.
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    public @interface ValueObject {
    }

    // Regulă de business care atinge mai multe agregate. Spring o găsește singur după această etichetă.
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    public @interface DomainService {
    }

    // Port: ce are nevoie domeniul de la persistență, fără să știe cum se face.
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    public @interface Repository {
    }
}
