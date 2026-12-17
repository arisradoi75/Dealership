package com.exemple.companie.domain.motorcycle;

import com.exemple.companie.domain.DDD;

import java.util.List;
import java.util.Optional;

@DDD.Repository
public interface MotorcycleRepository {

    Motorcycle save(Motorcycle motorcycle);

    void delete(Motorcycle motorcycle);

    Optional<Motorcycle> findById(Long id);

    // Blochează rândul până la finalul tranzacției, ca doi clienți să nu închirieze aceeași motocicletă.
    Optional<Motorcycle> findByIdForUpdate(Long id);

    List<Motorcycle> findAll();

    List<Motorcycle> findAllById(Iterable<Long> ids);

    boolean existsByLicensePlate(String licensePlate);


}
