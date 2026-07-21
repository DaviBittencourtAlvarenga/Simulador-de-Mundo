package com.simulador.api.profession;

import static org.hamcrest.Matchers.equalTo;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.simulador.application.profession.CreateProfessionRequest;
import com.simulador.application.profession.ProfessionResponse;
import com.simulador.application.profession.ProfessionService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ProfessionController.class)
class ProfessionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProfessionService professionService;

    @Test
    void shouldCreateProfession() throws Exception {
        ProfessionResponse response = new ProfessionResponse(1L, "Ferreiro", "ARTESANATO", 18, 16);

        when(professionService.create(any(CreateProfessionRequest.class))).thenReturn(response);

        mockMvc.perform(post("/professions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Ferreiro",
                                  "category": "ARTESANATO",
                                  "averageIncome": 18,
                                  "minimumAge": 16
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/professions/1"))
                .andExpect(jsonPath("$.name", equalTo("Ferreiro")))
                .andExpect(jsonPath("$.category", equalTo("ARTESANATO")));
    }

    @Test
    void shouldListProfessions() throws Exception {
        when(professionService.findAll()).thenReturn(List.of(
                new ProfessionResponse(1L, "Agricultor", "PRODUCAO", 10, 14)
        ));

        mockMvc.perform(get("/professions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", equalTo(1)))
                .andExpect(jsonPath("$[0].name", equalTo("Agricultor")));
    }

    @Test
    void shouldFindProfessionById() throws Exception {
        when(professionService.findById(1L)).thenReturn(
                new ProfessionResponse(1L, "Soldado", "MILITAR", 15, 16)
        );

        mockMvc.perform(get("/professions/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", equalTo(1)))
                .andExpect(jsonPath("$.name", equalTo("Soldado")));
    }
}
