package com.internship.day3.task2;

import com.internship.day3.task2.controller.ErrorDemoController.DemoRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void successEndpointReturns200() throws Exception {
        mockMvc.perform(get("/api/demo/success"))
                .andExpect(status().isOk())
                .andExpect(content().string("Application is working successfully!"));
    }

    @Test
    void notFoundReturns404() throws Exception {
        mockMvc.perform(get("/api/demo/not-found"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404))
                .andExpect(jsonPath("$.message")
                        .value("Requested resource was not found"));
    }

    @Test
    void invalidRequestReturns400() throws Exception {
        mockMvc.perform(get("/api/demo/invalid"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void invalidIdReturns400() throws Exception {
        mockMvc.perform(get("/api/demo/validate/0"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void validIdReturns200() throws Exception {
        mockMvc.perform(get("/api/demo/validate/5"))
                .andExpect(status().isOk())
                .andExpect(content().string("Valid ID: 5"));
    }

    @Test
    void blankNameReturns400() throws Exception {
        mockMvc.perform(post("/api/demo/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400));
    }

    @Test
    void validNameReturns200() throws Exception {
        mockMvc.perform(post("/api/demo/validate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Samiksha\"}"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello, Samiksha!"));
    }

    @Test
    void serverErrorReturns500() throws Exception {
        mockMvc.perform(get("/api/demo/server-error"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status").value(500))
                .andExpect(jsonPath("$.message")
                        .value("An unexpected error occurred"));
    }
}
