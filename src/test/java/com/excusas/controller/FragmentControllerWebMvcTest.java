package com.excusas.controller;

import com.excusas.dto.FragmentDTO;
import com.excusas.service.FragmentService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.hamcrest.Matchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FragmentController.class)
class FragmentControllerWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FragmentService fragmentService;

    @Test
    @DisplayName("GET /api/fragments returns list")
    void getAllFragments_returnsList() throws Exception {
        FragmentDTO f1 = FragmentDTO.builder().id(1L).texto("Fragment 1").tipo("CONTEXTO").build();
        FragmentDTO f2 = FragmentDTO.builder().id(2L).texto("Fragment 2").tipo("CAUSA").build();

        when(fragmentService.findAll()).thenReturn(Arrays.asList(f1, f2));

        mockMvc.perform(get("/api/fragments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].texto", is("Fragment 1")));
    }
}
