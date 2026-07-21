package com.simulador.api.family;

import com.simulador.application.family.CreateFamilyRequest;
import com.simulador.application.family.FamilyResponse;
import com.simulador.application.family.FamilyService;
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
public class FamilyController {

    private final FamilyService familyService;

    public FamilyController(FamilyService familyService) {
        this.familyService = familyService;
    }

    @PostMapping("/worlds/{worldId}/families")
    public ResponseEntity<FamilyResponse> create(
            @PathVariable Long worldId,
            @Valid @RequestBody CreateFamilyRequest request
    ) {
        FamilyResponse family = familyService.create(worldId, request);
        return ResponseEntity
                .created(URI.create("/families/" + family.id()))
                .body(family);
    }

    @GetMapping("/worlds/{worldId}/families")
    public List<FamilyResponse> findByWorld(@PathVariable Long worldId) {
        return familyService.findByWorld(worldId);
    }

    @GetMapping("/families/{id}")
    public FamilyResponse findById(@PathVariable Long id) {
        return familyService.findById(id);
    }
}
