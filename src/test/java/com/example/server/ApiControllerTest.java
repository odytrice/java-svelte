package com.example.server;

import com.example.server.controller.ApiController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ApiController.class)
class ApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void helloEndpointReturns200OK() throws Exception {
        mockMvc.perform(get("/api/hello"))
                .andExpect(status().isOk());
    }

    @Test
    void helloEndpointReturnsJsonContentType() throws Exception {
        mockMvc.perform(get("/api/hello"))
                .andExpect(content().contentType("application/json"));
    }

    @Test
    void helloEndpointReturnsCorrectMessage() throws Exception {
        mockMvc.perform(get("/api/hello"))
                .andExpect(jsonPath("$.text").value("Hello World from Java!"));
    }
}
