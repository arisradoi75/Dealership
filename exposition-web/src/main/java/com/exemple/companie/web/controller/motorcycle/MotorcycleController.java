package com.exemple.companie.web.controller.motorcycle;

import com.exemple.companie.service.motorcycle.MotorcycleService;
import com.exemple.companie.web.dto.motorcycle.AddMotorcycleRequest;
import com.exemple.companie.web.dto.motorcycle.MotorcycleResponse;
import com.exemple.companie.web.mapper.motorcycle.MotorcycleMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/motorcycles")
public class MotorcycleController {

    private final MotorcycleService motorcycleService;

    private final MotorcycleMapper motorcycleMapper;

    public MotorcycleController(MotorcycleService motorcycleService, MotorcycleMapper motorcycleMapper) {
        this.motorcycleService = motorcycleService;
        this.motorcycleMapper = motorcycleMapper;
    }

    @GetMapping("/all")
    public List<MotorcycleResponse> getAllMotorcycles() {
        return motorcycleMapper.toDto(motorcycleService.getMotorcycles());
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping("/add")
    public MotorcycleResponse addMotorcycle(@Valid @RequestBody AddMotorcycleRequest request) {
        return motorcycleMapper.toDto(motorcycleService.addMotorcycle(motorcycleMapper.fromDto(request)));
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMotorcycleById(@PathVariable Long id) {
        motorcycleService.deleteMotorcycleById(id);
    }
}
