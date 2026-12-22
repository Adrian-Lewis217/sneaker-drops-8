package com.pluralsight.sneakerdrops.controllers;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.services.SneakerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(SneakerController.class)
class SneakerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SneakerService sneakerService;

    @Test
    void getById_ExistingId_Return200WithModel() throws Exception {
        // Arrange
        Sneaker nike = new Sneaker(1,"Nike","Air Max 90",new BigDecimal("130.00"),2020,false);
        when(sneakerService.getById(1)).thenReturn(nike);

        // Act and Assert
        mockMvc.perform(get("/sneakers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.model").value("Air Max 90"));

    }

    @Test
    void getById_UnknownId_Returns404() throws Exception {
        // Arrange
        when(sneakerService.getById(9999)).thenReturn(null);

        // Act and Assert
        mockMvc.perform(get("/sneakers/9999"))
                .andExpect(status().isNotFound());

    }
}