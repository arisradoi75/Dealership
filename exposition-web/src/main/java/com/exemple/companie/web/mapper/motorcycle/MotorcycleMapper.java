package com.exemple.companie.web.mapper.motorcycle;

import com.exemple.companie.domain.motorcycle.Motorcycle;
import com.exemple.companie.web.dto.motorcycle.AddMotorcycleRequest;
import com.exemple.companie.web.dto.motorcycle.MotorcycleResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MotorcycleMapper {

    // Implementarea o generează MapStruct la compilare.
    MotorcycleResponse toDto(Motorcycle motorcycle);

    List<MotorcycleResponse> toDto(List<Motorcycle> motorcycles);

    // Scrisă de mână: Motorcycle nu are setteri și se creează doar prin register(), care verifică regulile.
    default Motorcycle fromDto(AddMotorcycleRequest request) {
        return Motorcycle.register(request.licensePlate(), request.brand(), request.model(), request.color(),
                request.manufactureYear(), request.fuelType(), request.horsepower(), request.dailyPrice(), request.motorcycleType());
    }
}
