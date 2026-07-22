package com.simulador.api.region;

import static org.hamcrest.Matchers.equalTo;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.simulador.application.region.CreateRegionRequest;
import com.simulador.application.region.RegionResponse;
import com.simulador.application.region.RegionService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(RegionController.class)
class RegionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RegionService regionService;

    @Test
    void shouldCreateRegionInsideContinent() throws Exception {
        RegionResponse response = new RegionResponse(
                1L,
                10L,
                20L,
                "Vale do Norte",
                "PLAINS",
                "DISCOVERED",
                12.0,
                -18.0,
                15
        );

        when(regionService.create(eq(20L), any(CreateRegionRequest.class))).thenReturn(response);

        mockMvc.perform(post("/continents/20/regions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Vale do Norte",
                                  "terrainType": "PLAINS",
                                  "discoveryStatus": "DISCOVERED",
                                  "centerLatitude": 12.0,
                                  "centerLongitude": -18.0,
                                  "dangerLevel": 15
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/regions/1"))
                .andExpect(jsonPath("$.continentId", equalTo(20)))
                .andExpect(jsonPath("$.name", equalTo("Vale do Norte")));
    }

    @Test
    void shouldListRegionsFromContinent() throws Exception {
        when(regionService.findByContinent(20L)).thenReturn(List.of(
                new RegionResponse(1L, 10L, 20L, "Vale do Norte", "PLAINS", "DISCOVERED", 12.0, -18.0, 15)
        ));

        mockMvc.perform(get("/continents/20/regions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", equalTo(1)))
                .andExpect(jsonPath("$[0].name", equalTo("Vale do Norte")));
    }

    @Test
    void shouldFindRegionById() throws Exception {
        when(regionService.findById(1L)).thenReturn(
                new RegionResponse(1L, 10L, 20L, "Vale do Norte", "PLAINS", "DISCOVERED", 12.0, -18.0, 15)
        );

        mockMvc.perform(get("/regions/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", equalTo(1)))
                .andExpect(jsonPath("$.continentId", equalTo(20)))
                .andExpect(jsonPath("$.name", equalTo("Vale do Norte")));
    }
}
