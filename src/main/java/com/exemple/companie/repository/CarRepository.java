package com.exemple.companie.repository;

import com.exemple.companie.model.Car;
import com.exemple.companie.model.CarType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long> {

    Car findByNrInmatriculare(String nrInmatriculare);
    void deleteByNrInmatriculare(String nrInmatriculare);

}
