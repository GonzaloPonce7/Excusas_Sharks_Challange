package com.excusas.controller;

import com.excusas.dto.FragmentDTO;
import com.excusas.model.Fragment;
import com.excusas.service.FragmentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FragmentController.class)
public class FragmentControllerMutationWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FragmentService fragmentService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createFragment_returnsCreated() throws Exception {
        Fragment request = Fragment.builder()
                .tipo(Fragment.TipoFragment.CONTEXTO)
                .texto("Texto de prueba")
                .roleId(1L)
                .build();

        FragmentDTO response = FragmentDTO.builder()
                .id(1L)
                .tipo("CONTEXTO")
                .texto("Texto de prueba")
                .roleId(1L)
                .build();

        when(fragmentService.create(any(Fragment.class))).thenReturn(response);

        mockMvc.perform(post("/api/fragments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void updateFragment_existing_returnsOk() throws Exception {
        Fragment request = Fragment.builder()
                .tipo(Fragment.TipoFragment.CAUSA)
                .texto("Actualizado")
                .roleId(2L)
                .build();

        FragmentDTO response = FragmentDTO.builder()
                .id(5L)
                .tipo("CAUSA")
                .texto("Actualizado")
                .roleId(2L)
                .build();

        when(fragmentService.update(eq(5L), any(Fragment.class))).thenReturn(response);

        mockMvc.perform(put("/api/fragments/5")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(5));
    }

    @Test
    void deleteFragment_returnsNoContent() throws Exception {
        doNothing().when(fragmentService).deleteById(3L);

        mockMvc.perform(delete("/api/fragments/3"))
                .andExpect(status().isNoContent());
    }
}
