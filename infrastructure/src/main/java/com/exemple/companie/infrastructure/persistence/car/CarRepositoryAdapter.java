package com.exemple.companie.infrastructure.persistence.car;

import com.exemple.companie.domain.car.Car;
import com.exemple.companie.domain.car.CarRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

// ADAPTOR: implementează portul din domain (CarRepository) folosind Spring Data.
// Dacă mâine schimbăm baza de date, se schimbă doar acest strat.
@Repository
class CarRepositoryAdapter implements CarRepository {

    private final JpaCarRepository jpa;

    CarRepositoryAdapter(JpaCarRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Car save(Car car) {
        return jpa.save(car);
    }

    @Override
    public void delete(Car car) {
        jpa.delete(car);
    }

    @Override
    public Optional<Car> findByIdForUpdate(Long id) {
        return jpa.findByIdForUpdate(id);
    }

    @Override
    public boolean existsByLicensePlate(String licensePlate) {
        return jpa.existsByLicensePlate(licensePlate);
    }

    @Override
    public List<Car> findAll() {
        return jpa.findAll();
    }

    @Override
    public List<Car> findAllById(Collection<Long> ids) {
        return jpa.findAllById(ids);
    }

    @Override
    public List<Car> findByBrand(String brand) {
        return jpa.findByBrand(brand);
    }

    @Override
    public List<Car> findAllOrderByDailyPriceAsc() {
        return jpa.findAllByOrderByDailyPriceAsc();
    }

    @Override
    public List<Car> findAllOrderByDailyPriceDesc() {
        return jpa.findAllByOrderByDailyPriceDesc();
    }
}
