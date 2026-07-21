package com.simulador.api.character;

import com.simulador.application.character.CharacterResponse;
import com.simulador.application.character.CharacterService;
import com.simulador.application.character.CreateCharacterRequest;
import com.simulador.application.character.UpdateFamilyLinksRequest;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CharacterController {

    private final CharacterService characterService;

    public CharacterController(CharacterService characterService) {
        this.characterService = characterService;
    }

    @PostMapping("/worlds/{worldId}/characters")
    public ResponseEntity<CharacterResponse> create(
            @PathVariable Long worldId,
            @Valid @RequestBody CreateCharacterRequest request
    ) {
        CharacterResponse character = characterService.create(worldId, request);
        return ResponseEntity
                .created(URI.create("/characters/" + character.id()))
                .body(character);
    }

    @GetMapping("/worlds/{worldId}/characters")
    public List<CharacterResponse> findByWorld(@PathVariable Long worldId) {
        return characterService.findByWorld(worldId);
    }

    @GetMapping("/characters/{id}")
    public CharacterResponse findById(@PathVariable Long id) {
        return characterService.findById(id);
    }

    @PatchMapping("/characters/{id}/family-links")
    public CharacterResponse updateFamilyLinks(
            @PathVariable Long id,
            @RequestBody UpdateFamilyLinksRequest request
    ) {
        return characterService.updateFamilyLinks(id, request);
    }
}
