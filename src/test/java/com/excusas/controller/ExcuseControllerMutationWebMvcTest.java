package com.excusas.controller;

import com.excusas.dto.ExcuseResponse;
import com.excusas.dto.LawDTO;
import com.excusas.dto.MemeDTO;
import com.excusas.service.ExcuseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ExcuseController.class)
public class ExcuseControllerMutationWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ExcuseService excuseService;



    @Test
    void getByRole_returnsOk() throws Exception {
        ExcuseResponse resp = ExcuseResponse.builder()
                .id("1")
                .texto("Excusa para rol")
                .build();

        when(excuseService.generateByRole(eq("dev"), any(), eq(false), eq(false)))
                .thenReturn(resp);

        mockMvc.perform(get("/api/excuses/role/dev"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.texto").value("Excusa para rol"));
    }

    @Test
    void getDaily_returnsOk() throws Exception {
        ExcuseResponse resp = ExcuseResponse.builder()
                .id("2")
                .texto("Excusa diaria")
                .build();

        when(excuseService.generateDaily(eq(false), eq(false), any()))
                .thenReturn(resp);

        mockMvc.perform(get("/api/excuses/daily"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.texto").value("Excusa diaria"));
    }

    @Test
    void getMeme_and_getLaw_returnOk() throws Exception {
        MemeDTO meme = MemeDTO.builder().id(1L).url("http://img").build();
        LawDTO law = LawDTO.builder().id(1L).texto("Principio X").build();

        when(excuseService.getRandomMeme(any())).thenReturn(meme);
        when(excuseService.getRandomLaw()).thenReturn(law);

        mockMvc.perform(get("/api/excuses/meme"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.url").value("http://img"));

        mockMvc.perform(get("/api/excuses/law"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.texto").value("Principio X"));
    }
}
