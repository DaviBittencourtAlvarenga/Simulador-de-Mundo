package com.simulador.api.world;

import com.simulador.application.world.AdvanceTimeRequest;
import com.simulador.application.world.AdvanceTimeResponse;
import com.simulador.application.world.CreateWorldRequest;
import com.simulador.application.world.WorldResponse;
import com.simulador.application.world.WorldService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/worlds")
public class WorldController {

    private final WorldService worldService;

    public WorldController(WorldService worldService) {
        this.worldService = worldService;
    }

    @PostMapping
    public ResponseEntity<WorldResponse> create(@Valid @RequestBody CreateWorldRequest request) {
        WorldResponse world = worldService.create(request);
        return ResponseEntity
                .created(URI.create("/worlds/" + world.id()))
                .body(world);
    }

    @GetMapping
    public List<WorldResponse> findAll() {
        return worldService.findAll();
    }

    @GetMapping("/{id}")
    public WorldResponse findById(@PathVariable Long id) {
        return worldService.findById(id);
    }

    @PostMapping("/{id}/advance-time")
    public AdvanceTimeResponse advanceTime(
            @PathVariable Long id,
            @Valid @RequestBody AdvanceTimeRequest request
    ) {
        return worldService.advanceTime(id, request);
    }
}
