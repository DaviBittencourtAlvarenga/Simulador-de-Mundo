package com.simulador.api.profession;

import com.simulador.application.profession.CreateProfessionRequest;
import com.simulador.application.profession.ProfessionResponse;
import com.simulador.application.profession.ProfessionService;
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
@RequestMapping("/professions")
public class ProfessionController {

    private final ProfessionService professionService;

    public ProfessionController(ProfessionService professionService) {
        this.professionService = professionService;
    }

    @PostMapping
    public ResponseEntity<ProfessionResponse> create(@Valid @RequestBody CreateProfessionRequest request) {
        ProfessionResponse profession = professionService.create(request);
        return ResponseEntity
                .created(URI.create("/professions/" + profession.id()))
                .body(profession);
    }

    @GetMapping
    public List<ProfessionResponse> findAll() {
        return professionService.findAll();
    }

    @GetMapping("/{id}")
    public ProfessionResponse findById(@PathVariable Long id) {
        return professionService.findById(id);
    }
}
