package com.example.smart_glasses;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class FrameApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAllFramesShouldReturnSuccess() throws Exception {

        mockMvc.perform(get("/api/frames"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                .andExpect(jsonPath("$").isArray());
    }

    @Test
    void getFrameWithInvalidIdShouldReturnBadRequest() throws Exception {

        mockMvc.perform(get("/api/frames/not-a-number"))
                .andExpect(status().isBadRequest());
    }
}