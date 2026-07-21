package com.simulador.api.character;

import static org.hamcrest.Matchers.equalTo;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.simulador.application.character.CharacterResponse;
import com.simulador.application.character.CharacterService;
import com.simulador.application.character.CreateCharacterRequest;
import com.simulador.application.character.PersonalityResponse;
import com.simulador.domain.character.CharacterSex;
import com.simulador.domain.character.LifeStatus;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(CharacterController.class)
class CharacterControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CharacterService characterService;

    @Test
    void shouldCreateCharacterInsideWorld() throws Exception {
        CharacterResponse response = characterResponse();

        when(characterService.create(eq(10L), any(CreateCharacterRequest.class))).thenReturn(response);

        mockMvc.perform(post("/worlds/10/characters")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "cityId": 3,
                                  "professionId": 2,
                                  "firstName": "Elira",
                                  "lastName": "Varin",
                                  "sex": "FEMALE",
                                  "species": "Humano",
                                  "birthYear": 1,
                                  "wealth": 12,
                                  "health": 90,
                                  "fertility": 75,
                                  "personality": {
                                    "courage": 60,
                                    "ambition": 55,
                                    "empathy": 70,
                                    "aggressiveness": 20,
                                    "loyalty": 80,
                                    "greed": 25,
                                    "sociability": 65,
                                    "religiosity": 40,
                                    "intelligence": 68,
                                    "discipline": 72
                                  }
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/characters/1"))
                .andExpect(jsonPath("$.worldId", equalTo(10)))
                .andExpect(jsonPath("$.cityName", equalTo("Valemor")))
                .andExpect(jsonPath("$.fullName", equalTo("Elira Varin")))
                .andExpect(jsonPath("$.lifeStatus", equalTo("ALIVE")));
    }

    @Test
    void shouldListCharactersFromWorld() throws Exception {
        when(characterService.findByWorld(10L)).thenReturn(List.of(characterResponse()));

        mockMvc.perform(get("/worlds/10/characters"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", equalTo(1)))
                .andExpect(jsonPath("$[0].fullName", equalTo("Elira Varin")));
    }

    @Test
    void shouldFindCharacterById() throws Exception {
        when(characterService.findById(1L)).thenReturn(characterResponse());

        mockMvc.perform(get("/characters/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", equalTo(1)))
                .andExpect(jsonPath("$.personality.courage", equalTo(60)));
    }

    @Test
    void shouldUpdateFamilyLinks() throws Exception {
        CharacterResponse response = characterResponseWithFamilyLinks();

        when(characterService.updateFamilyLinks(eq(1L), any())).thenReturn(response);

        mockMvc.perform(patch("/characters/1/family-links")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "fatherId": 2,
                                  "motherId": 3,
                                  "spouseId": 4
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fatherName", equalTo("Aldren Varin")))
                .andExpect(jsonPath("$.motherName", equalTo("Mara Varin")))
                .andExpect(jsonPath("$.spouseName", equalTo("Darion Elen")));
    }

    private CharacterResponse characterResponse() {
        return new CharacterResponse(
                1L,
                10L,
                3L,
                "Valemor",
                2L,
                "Agricultor",
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                "Elira",
                "Varin",
                "Elira Varin",
                CharacterSex.FEMALE,
                "Humano",
                1,
                null,
                19,
                LifeStatus.ALIVE,
                12,
                90,
                75,
                new PersonalityResponse(60, 55, 70, 20, 80, 25, 65, 40, 68, 72)
        );
    }

    private CharacterResponse characterResponseWithFamilyLinks() {
        return new CharacterResponse(
                1L,
                10L,
                3L,
                "Valemor",
                2L,
                "Agricultor",
                7L,
                "Varin",
                2L,
                "Aldren Varin",
                3L,
                "Mara Varin",
                4L,
                "Darion Elen",
                "Elira",
                "Varin",
                "Elira Varin",
                CharacterSex.FEMALE,
                "Humano",
                1,
                null,
                19,
                LifeStatus.ALIVE,
                12,
                90,
                75,
                new PersonalityResponse(60, 55, 70, 20, 80, 25, 65, 40, 68, 72)
        );
    }
}
