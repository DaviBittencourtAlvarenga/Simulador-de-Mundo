package com.simulador.api.health;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")
    public HealthResponse health() {
        return new HealthResponse("ok", "Simulador de Mundo Vivo");
    }

    public record HealthResponse(String status, String application) {
    }
}
