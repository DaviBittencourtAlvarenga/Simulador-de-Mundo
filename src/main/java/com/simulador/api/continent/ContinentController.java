package com.simulador.api.continent;

import com.simulador.application.continent.ContinentResponse;
import com.simulador.application.continent.ContinentService;
import com.simulador.application.continent.CreateContinentRequest;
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
public class ContinentController {

    private final ContinentService continentService;

    public ContinentController(ContinentService continentService) {
        this.continentService = continentService;
    }

    @PostMapping("/worlds/{worldId}/continents")
    public ResponseEntity<ContinentResponse> create(
            @PathVariable Long worldId,
            @Valid @RequestBody CreateContinentRequest request
    ) {
        ContinentResponse continent = continentService.create(worldId, request);
        return ResponseEntity
                .created(URI.create("/continents/" + continent.id()))
                .body(continent);
    }

    @GetMapping("/worlds/{worldId}/continents")
    public List<ContinentResponse> findByWorld(@PathVariable Long worldId) {
        return continentService.findByWorld(worldId);
    }

    @GetMapping("/continents/{id}")
    public ContinentResponse findById(@PathVariable Long id) {
        return continentService.findById(id);
    }
}
