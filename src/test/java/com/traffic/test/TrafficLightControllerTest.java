package com.traffic.test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.traffic.domain.Direction;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Set;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TrafficLightControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldChangeTrafficSequenceViaApi() throws Exception {
        mockMvc.perform(post("/api/traffic/sequence")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(Set.of(Direction.NORTH))))
                .andExpect(status().isOk());
    }

    @Test
    void shouldReturnCurrentState() throws Exception {
        mockMvc.perform(get("/api/traffic/state"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lights").exists());
    }
}
