package com.example.smart_glasses;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class FrameValidationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @WithMockUser(roles = "ADMIN")
    void createFrameWithInvalidDataShouldReturnBadRequest() throws Exception {

        String invalidFrame = """
                {
                    "frameName": "",
                    "price": -10
                }
                """;

        mockMvc.perform(post("/api/frames")
                .contentType(APPLICATION_JSON)
                .content(invalidFrame))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation failed"))
                .andExpect(jsonPath("$.details.frameName").exists())
                .andExpect(jsonPath("$.details.price").exists());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void createMatchWithInvalidScoreShouldReturnBadRequest() throws Exception {

        String invalidMatch = """
                {
                    "shapeId": 1,
                    "frameId": 1,
                    "suitabilityScore": 150
                }
                """;

        mockMvc.perform(post("/api/matches")
                .contentType(APPLICATION_JSON)
                .content(invalidMatch))
                .andExpect(status().isBadRequest());
    }
}