package com.simulador.api.family;

import static org.hamcrest.Matchers.equalTo;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.simulador.application.family.CreateFamilyRequest;
import com.simulador.application.family.FamilyResponse;
import com.simulador.application.family.FamilyService;
import com.simulador.domain.family.FamilyStatus;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(FamilyController.class)
class FamilyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FamilyService familyService;

    @Test
    void shouldCreateFamilyInsideWorld() throws Exception {
        FamilyResponse response = familyResponse();

        when(familyService.create(eq(10L), any(CreateFamilyRequest.class))).thenReturn(response);

        mockMvc.perform(post("/worlds/10/families")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Varin",
                                  "founderId": 5,
                                  "originCityId": 3,
                                  "currentCityId": 3,
                                  "wealth": 25,
                                  "reputation": 10
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/families/1"))
                .andExpect(jsonPath("$.worldId", equalTo(10)))
                .andExpect(jsonPath("$.name", equalTo("Varin")))
                .andExpect(jsonPath("$.founderName", equalTo("Elira Varin")))
                .andExpect(jsonPath("$.status", equalTo("ACTIVE")));
    }

    @Test
    void shouldListFamiliesFromWorld() throws Exception {
        when(familyService.findByWorld(10L)).thenReturn(List.of(familyResponse()));

        mockMvc.perform(get("/worlds/10/families"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", equalTo(1)))
                .andExpect(jsonPath("$[0].name", equalTo("Varin")));
    }

    @Test
    void shouldFindFamilyById() throws Exception {
        when(familyService.findById(1L)).thenReturn(familyResponse());

        mockMvc.perform(get("/families/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", equalTo(1)))
                .andExpect(jsonPath("$.currentCityName", equalTo("Valemor")));
    }

    private FamilyResponse familyResponse() {
        return new FamilyResponse(
                1L,
                10L,
                "Varin",
                5L,
                "Elira Varin",
                3L,
                "Valemor",
                3L,
                "Valemor",
                25,
                10,
                FamilyStatus.ACTIVE
        );
    }
}
