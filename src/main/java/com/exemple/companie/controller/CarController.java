package com.exemple.companie.controller;

import com.exemple.companie.model.Car;
import com.exemple.companie.repository.CarRepository;
import com.exemple.companie.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarService carService;
    @Autowired
    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/all")
    public List<Car> getAllCars(){
        return carService.getCars();
    }

    @PreAuthorize(("hasAuthority('ADMIN')"))
    @PostMapping("/add")
    public void addCar(@RequestBody Car car){
        carService.addCar(car);
    }
    @DeleteMapping("/delete/{id}")
    public void deleteCarById(@PathVariable Long id){
        carService.deleteCarById(id);
    }

    @GetMapping("/brand/{marca}")
    public List<Car> getCarFromBrand(@PathVariable String marca){
        return carService.getCarFromBrand(marca);
    }

    @GetMapping("/priceAsc")
    public List<Car> getCarByPriceAsc(){
        return carService.getCarByPriceAsc();
    }

    @GetMapping("/priceDesc")
    public List<Car> getCarByPriceDesc(){
        return carService.getCarByPriceDesc();
    }

}
