package com.simulador.api.city;

import static org.hamcrest.Matchers.equalTo;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.simulador.application.city.CityResponse;
import com.simulador.application.city.CityService;
import com.simulador.application.city.CreateCityRequest;
import com.simulador.domain.city.CityStatus;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(CityController.class)
class CityControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CityService cityService;

    @Test
    void shouldCreateCityInsideWorld() throws Exception {
        CityResponse response = new CityResponse(
                1L,
                10L,
                "Valemor",
                "Vale do Norte",
                null,
                1,
                120,
                50,
                70,
                300,
                500,
                CityStatus.ACTIVE
        );

        when(cityService.create(eq(10L), any(CreateCityRequest.class))).thenReturn(response);

        mockMvc.perform(post("/worlds/10/cities")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Valemor",
                                  "region": "Vale do Norte",
                                  "foundingYear": 1,
                                  "population": 120,
                                  "wealth": 50,
                                  "security": 70,
                                  "availableFood": 300,
                                  "populationCapacity": 500
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/cities/1"))
                .andExpect(jsonPath("$.worldId", equalTo(10)))
                .andExpect(jsonPath("$.name", equalTo("Valemor")))
                .andExpect(jsonPath("$.status", equalTo("ACTIVE")));
    }

    @Test
    void shouldListCitiesFromWorld() throws Exception {
        when(cityService.findByWorld(10L)).thenReturn(List.of(
                new CityResponse(1L, 10L, "Valemor", "Vale do Norte", null, 1, 120, 50, 70, 300, 500, CityStatus.ACTIVE)
        ));

        mockMvc.perform(get("/worlds/10/cities"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", equalTo(1)))
                .andExpect(jsonPath("$[0].name", equalTo("Valemor")));
    }

    @Test
    void shouldFindCityById() throws Exception {
        when(cityService.findById(1L)).thenReturn(
                new CityResponse(1L, 10L, "Valemor", "Vale do Norte", null, 1, 120, 50, 70, 300, 500, CityStatus.ACTIVE)
        );

        mockMvc.perform(get("/cities/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", equalTo(1)))
                .andExpect(jsonPath("$.worldId", equalTo(10)))
                .andExpect(jsonPath("$.name", equalTo("Valemor")));
    }
}
