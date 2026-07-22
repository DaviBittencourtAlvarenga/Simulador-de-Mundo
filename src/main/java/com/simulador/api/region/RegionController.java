package com.simulador.api.region;

import com.simulador.application.region.CreateRegionRequest;
import com.simulador.application.region.RegionResponse;
import com.simulador.application.region.RegionService;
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
public class RegionController {

    private final RegionService regionService;

    public RegionController(RegionService regionService) {
        this.regionService = regionService;
    }

    @PostMapping("/continents/{continentId}/regions")
    public ResponseEntity<RegionResponse> create(
            @PathVariable Long continentId,
            @Valid @RequestBody CreateRegionRequest request
    ) {
        RegionResponse region = regionService.create(continentId, request);
        return ResponseEntity
                .created(URI.create("/regions/" + region.id()))
                .body(region);
    }

    @GetMapping("/continents/{continentId}/regions")
    public List<RegionResponse> findByContinent(@PathVariable Long continentId) {
        return regionService.findByContinent(continentId);
    }

    @GetMapping("/regions/{id}")
    public RegionResponse findById(@PathVariable Long id) {
        return regionService.findById(id);
    }
}
