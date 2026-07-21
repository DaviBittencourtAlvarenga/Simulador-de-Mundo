package com.simulador.api.city;

import com.simulador.application.city.CityResponse;
import com.simulador.application.city.CityService;
import com.simulador.application.city.CreateCityRequest;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CityController {

    private final CityService cityService;

    public CityController(CityService cityService) {
        this.cityService = cityService;
    }

    @PostMapping("/worlds/{worldId}/cities")
    public ResponseEntity<CityResponse> create(
            @PathVariable Long worldId,
            @Valid @RequestBody CreateCityRequest request
    ) {
        CityResponse city = cityService.create(worldId, request);
        return ResponseEntity
                .created(URI.create("/cities/" + city.id()))
                .body(city);
    }

    @GetMapping("/worlds/{worldId}/cities")
    public List<CityResponse> findByWorld(@PathVariable Long worldId) {
        return cityService.findByWorld(worldId);
    }

    @GetMapping("/cities/{id}")
    public CityResponse findById(@PathVariable Long id) {
        return cityService.findById(id);
    }
}
