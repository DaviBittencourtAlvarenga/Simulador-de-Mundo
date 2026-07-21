package com.simulador.api.event;

import static org.hamcrest.Matchers.equalTo;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.simulador.application.event.EventResponse;
import com.simulador.application.event.EventService;
import com.simulador.domain.event.EventType;
import com.simulador.domain.event.EventVisibility;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(EventController.class)
class EventControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EventService eventService;

    @Test
    void shouldListWorldEvents() throws Exception {
        when(eventService.findByWorld(10L)).thenReturn(List.of(eventResponse()));

        mockMvc.perform(get("/worlds/10/events"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].type", equalTo("CITY_FOUNDED")))
                .andExpect(jsonPath("$[0].cityName", equalTo("Valemor")));
    }

    @Test
    void shouldListCharacterEvents() throws Exception {
        when(eventService.findByCharacter(5L)).thenReturn(List.of(eventResponse()));

        mockMvc.perform(get("/characters/5/events"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].characterName", equalTo("Elira Varin")));
    }

    @Test
    void shouldListCityEvents() throws Exception {
        when(eventService.findByCity(3L)).thenReturn(List.of(eventResponse()));

        mockMvc.perform(get("/cities/3/events"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].cityId", equalTo(3)));
    }

    @Test
    void shouldListFamilyEvents() throws Exception {
        when(eventService.findByFamily(7L)).thenReturn(List.of(eventResponse()));

        mockMvc.perform(get("/families/7/events"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].familyName", equalTo("Varin")));
    }

    private EventResponse eventResponse() {
        return new EventResponse(
                1L,
                10L,
                5L,
                "Elira Varin",
                3L,
                "Valemor",
                7L,
                "Varin",
                EventType.CITY_FOUNDED,
                "Cidade fundada",
                "A cidade de Valemor foi fundada.",
                1,
                50,
                EventVisibility.PUBLIC,
                "CityService"
        );
    }
}
