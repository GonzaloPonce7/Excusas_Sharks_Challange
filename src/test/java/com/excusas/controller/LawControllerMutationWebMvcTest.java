package com.excusas.controller;

import com.excusas.dto.LawDTO;
import com.excusas.model.Law;
import com.excusas.service.LawService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LawController.class)
class LawControllerMutationWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LawService lawService;

    @Test
    void create_returnsCreated() throws Exception {
        LawDTO dto = new LawDTO();
        dto.setId(99L);
        dto.setNombre("CreatedLaw");

        when(lawService.create(any(Law.class))).thenReturn(dto);

        String body = "{\"nombre\":\"CreatedLaw\", \"texto\":\"X\"}";

        mockMvc.perform(post("/api/laws")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(99)))
                .andExpect(jsonPath("$.nombre", is("CreatedLaw")));
    }

    @Test
    void update_returnsOkOrNotFound() throws Exception {
        LawDTO dto = new LawDTO();
        dto.setId(5L);
        dto.setNombre("Updated");

    when(lawService.update(org.mockito.ArgumentMatchers.eq(5L), any(Law.class))).thenReturn(dto);

        String body = "{\"nombre\":\"Updated\", \"texto\":\"Y\"}";

        mockMvc.perform(put("/api/laws/5")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(5)))
                .andExpect(jsonPath("$.nombre", is("Updated")));
    }

    @Test
    void delete_returnsNoContent() throws Exception {
        doNothing().when(lawService).deleteById(7L);

        mockMvc.perform(delete("/api/laws/7"))
                .andExpect(status().isNoContent());
    }
}
