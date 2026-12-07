package com.exemple.companie.controller;

import com.exemple.companie.dto.AddCarRequest;
import com.exemple.companie.dto.CarResponse;
import com.exemple.companie.service.CarService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/all")
    public List<CarResponse> getAllCars() {
        return carService.getCars();
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping("/add")
    public CarResponse addCar(@Valid @RequestBody AddCarRequest request) {
        return carService.addCar(request);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCarById(@PathVariable Long id) {
        carService.deleteCarById(id);
    }

    @GetMapping("/brand/{marca}")
    public List<CarResponse> getCarFromBrand(@PathVariable String marca) {
        return carService.getCarFromBrand(marca);
    }

    @GetMapping("/priceAsc")
    public List<CarResponse> getCarByPriceAsc() {
        return carService.getCarByPriceAsc();
    }

    @GetMapping("/priceDesc")
    public List<CarResponse> getCarByPriceDesc() {
        return carService.getCarByPriceDesc();
    }
}
