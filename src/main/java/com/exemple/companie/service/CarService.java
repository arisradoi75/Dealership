package com.exemple.companie.service;

import com.exemple.companie.model.Car;
import com.exemple.companie.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static java.util.Locale.filter;

@Service
public class CarService {

    private CarRepository carRepository;

    @Autowired
    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public void addCar(Car car){
        carRepository.save(car);
    }

    public void deleteCarById(Long id){
        carRepository.deleteById(id);
    }
    public List<Car> getCars(){
        return carRepository.findAll();
    }

    public List<Car> getCarFromBrand(String marca){
        return carRepository.findAll().stream()
                .filter(car -> marca.equals(car.getMarca()))
                .collect(Collectors.toList());
    }

    public List<Car> getCarByPriceAsc(){
        return carRepository.findAll().stream()
                .sorted((c1,c2) -> Double.compare(c1.getPret(),c2.getPret()))
                .collect(Collectors.toList());
    }

    public List<Car>getCarByPriceDesc(){
        return carRepository.findAll().stream()
                .sorted((c1,c2) -> Double.compare(c2.getPret(),c1.getPret()))
                .collect(Collectors.toList());
    }

}
