package com.excusas.controller;

import com.excusas.dto.MemeDTO;
import com.excusas.service.MemeService;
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

@WebMvcTest(MemeController.class)
class MemeControllerWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MemeService memeService;

    @Test
    void getAll_returnsList() throws Exception {
        MemeDTO dto = new MemeDTO();
        dto.setId(1L);
        dto.setTexto("Haha");

        when(memeService.findAll()).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/memes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].texto", is("Haha")));
    }

    @Test
    void getById_returnsItem() throws Exception {
        MemeDTO dto = new MemeDTO();
        dto.setId(2L);
        dto.setTexto("M2");

        when(memeService.findById(2L)).thenReturn(java.util.Optional.of(dto));

        mockMvc.perform(get("/api/memes/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(2)))
                .andExpect(jsonPath("$.texto", is("M2")));
    }
}
