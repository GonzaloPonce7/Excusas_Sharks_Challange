package com.excusas.controller;

import com.excusas.dto.LawDTO;
import com.excusas.service.LawService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.is;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LawController.class)
class LawControllerWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LawService lawService;

    @Test
    void getAll_returnsList() throws Exception {
        LawDTO dto = new LawDTO();
        dto.setId(1L);
        dto.setNombre("L1");

        when(lawService.findAll()).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/laws"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].nombre", is("L1")));
    }

    @Test
    void getById_returnsItem() throws Exception {
        LawDTO dto = new LawDTO();
        dto.setId(2L);
        dto.setNombre("LawX");

        when(lawService.findById(2L)).thenReturn(java.util.Optional.of(dto));

        mockMvc.perform(get("/api/laws/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(2)))
                .andExpect(jsonPath("$.nombre", is("LawX")));
    }
}
