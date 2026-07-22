package com.simulador.api.continent;

import static org.hamcrest.Matchers.equalTo;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.simulador.application.continent.ContinentResponse;
import com.simulador.application.continent.ContinentService;
import com.simulador.application.continent.CreateContinentRequest;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ContinentController.class)
class ContinentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ContinentService continentService;

    @Test
    void shouldCreateContinentInsideWorld() throws Exception {
        ContinentResponse response = new ContinentResponse(
                1L,
                10L,
                "Dewelight",
                "DISCOVERED",
                -8.0,
                20.0,
                1.0
        );

        when(continentService.create(eq(10L), any(CreateContinentRequest.class))).thenReturn(response);

        mockMvc.perform(post("/worlds/10/continents")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Dewelight",
                                  "discoveryStatus": "DISCOVERED",
                                  "centerLatitude": -8.0,
                                  "centerLongitude": 20.0,
                                  "mapScale": 1.0
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/continents/1"))
                .andExpect(jsonPath("$.worldId", equalTo(10)))
                .andExpect(jsonPath("$.name", equalTo("Dewelight")));
    }

    @Test
    void shouldListContinentsFromWorld() throws Exception {
        when(continentService.findByWorld(10L)).thenReturn(List.of(
                new ContinentResponse(1L, 10L, "Dewelight", "DISCOVERED", -8.0, 20.0, 1.0)
        ));

        mockMvc.perform(get("/worlds/10/continents"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", equalTo(1)))
                .andExpect(jsonPath("$[0].name", equalTo("Dewelight")));
    }

    @Test
    void shouldFindContinentById() throws Exception {
        when(continentService.findById(1L)).thenReturn(
                new ContinentResponse(1L, 10L, "Dewelight", "DISCOVERED", -8.0, 20.0, 1.0)
        );

        mockMvc.perform(get("/continents/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", equalTo(1)))
                .andExpect(jsonPath("$.worldId", equalTo(10)))
                .andExpect(jsonPath("$.name", equalTo("Dewelight")));
    }
}
