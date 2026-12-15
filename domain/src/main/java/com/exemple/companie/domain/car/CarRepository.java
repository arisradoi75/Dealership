package com.exemple.companie.domain.car;

import com.exemple.companie.domain.DDD;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

// PORT: domeniul spune ce are nevoie. Cum se face efectiv (SQL, JPA) decide infrastructure.
@DDD.Repository
public interface CarRepository {

    Car save(Car car);

    void delete(Car car);

    // Blochează rândul până la finalul tranzacției, ca doi clienți să nu închirieze aceeași mașină.
    Optional<Car> findByIdForUpdate(Long id);

    boolean existsByLicensePlate(String licensePlate);

    List<Car> findAll();

    List<Car> findAllById(Collection<Long> ids);

    List<Car> findByBrand(String brand);

    List<Car> findAllOrderByDailyPriceAsc();

    List<Car> findAllOrderByDailyPriceDesc();
}
