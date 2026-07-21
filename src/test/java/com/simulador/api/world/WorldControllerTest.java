package com.simulador.api.world;

import static org.hamcrest.Matchers.equalTo;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.simulador.application.world.AdvanceTimeRequest;
import com.simulador.application.world.AdvanceTimeResponse;
import com.simulador.application.world.CreateWorldRequest;
import com.simulador.application.world.WorldResponse;
import com.simulador.application.world.WorldService;
import com.simulador.domain.world.WorldStatus;
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(WorldController.class)
class WorldControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private WorldService worldService;

    @Test
    void shouldCreateWorld() throws Exception {
        WorldResponse response = new WorldResponse(
                1L,
                "Eldoria",
                1,
                LocalDate.of(1, 1, 1),
                12345L,
                WorldStatus.ACTIVE
        );

        when(worldService.create(any(CreateWorldRequest.class))).thenReturn(response);

        mockMvc.perform(post("/worlds")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Eldoria",
                                  "initialYear": 1,
                                  "randomSeed": 12345
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/worlds/1"))
                .andExpect(jsonPath("$.name", equalTo("Eldoria")))
                .andExpect(jsonPath("$.currentYear", equalTo(1)))
                .andExpect(jsonPath("$.status", equalTo("ACTIVE")));
    }

    @Test
    void shouldListWorlds() throws Exception {
        when(worldService.findAll()).thenReturn(List.of(
                new WorldResponse(1L, "Eldoria", 1, LocalDate.of(1, 1, 1), 12345L, WorldStatus.ACTIVE)
        ));

        mockMvc.perform(get("/worlds"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", equalTo(1)))
                .andExpect(jsonPath("$[0].name", equalTo("Eldoria")));
    }

    @Test
    void shouldFindWorldById() throws Exception {
        when(worldService.findById(1L)).thenReturn(
                new WorldResponse(1L, "Eldoria", 1, LocalDate.of(1, 1, 1), 12345L, WorldStatus.ACTIVE)
        );

        mockMvc.perform(get("/worlds/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", equalTo(1)))
                .andExpect(jsonPath("$.name", equalTo("Eldoria")));
    }

    @Test
    void shouldAdvanceWorldTime() throws Exception {
        when(worldService.advanceTime(eq(1L), any(AdvanceTimeRequest.class))).thenReturn(
                new AdvanceTimeResponse(1L, 10, 15, 5, 0, 0, 0, 0, 1)
        );

        mockMvc.perform(post("/worlds/1/advance-time")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "years": 5
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.worldId", equalTo(1)))
                .andExpect(jsonPath("$.previousYear", equalTo(10)))
                .andExpect(jsonPath("$.currentYear", equalTo(15)))
                .andExpect(jsonPath("$.eventsCreated", equalTo(1)));
    }
}
