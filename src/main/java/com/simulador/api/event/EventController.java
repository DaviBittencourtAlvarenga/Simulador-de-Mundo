package com.simulador.api.event;

import com.simulador.application.event.EventResponse;
import com.simulador.application.event.EventService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/worlds/{worldId}/events")
    public List<EventResponse> findByWorld(@PathVariable Long worldId) {
        return eventService.findByWorld(worldId);
    }

    @GetMapping("/characters/{characterId}/events")
    public List<EventResponse> findByCharacter(@PathVariable Long characterId) {
        return eventService.findByCharacter(characterId);
    }

    @GetMapping("/cities/{cityId}/events")
    public List<EventResponse> findByCity(@PathVariable Long cityId) {
        return eventService.findByCity(cityId);
    }

    @GetMapping("/families/{familyId}/events")
    public List<EventResponse> findByFamily(@PathVariable Long familyId) {
        return eventService.findByFamily(familyId);
    }
}
