package com.excusas.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.excusas.dto.ExcuseResponse;
import com.excusas.dto.MemeDTO;
import com.excusas.dto.LawDTO;
import com.excusas.dto.FragmentDTO;
import com.excusas.service.ExcuseService;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.mockito.Mockito.*;

@WebMvcTest(ExcuseController.class)
class ExcuseControllerWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ExcuseService excuseService;

    @Test
    void getRandom_noParams_returnsExcuse() throws Exception {
        ExcuseResponse resp = ExcuseResponse.builder()
            .id("1")
            .texto("Test excuse")
            .contexto(new FragmentDTO())
            .causa(new FragmentDTO())
            .consecuencia(new FragmentDTO())
            .recomendacion(new FragmentDTO())
            .seed(null)
            .variante("SIMPLE")
            .build();

        when(excuseService.generateRandom(null, false, false, null)).thenReturn(resp);

        mockMvc.perform(get("/api/excuses/random"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id", is("1")))
            .andExpect(jsonPath("$.texto", is("Test excuse")));
    }

    @Test
    void getRandom_withSeed_returnsSeededExcuse() throws Exception {
        ExcuseResponse resp = ExcuseResponse.builder()
            .id("2")
            .texto("Seeded excuse")
            .seed(12345L)
            .variante("SIMPLE")
            .build();

        when(excuseService.generateRandom(12345L, false, false, null)).thenReturn(resp);

        mockMvc.perform(get("/api/excuses/random").param("seed", "12345"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.seed", is(12345)));
    }

    @Test
    void getMeme_returnsMeme() throws Exception {
        MemeDTO meme = new MemeDTO();
        meme.setId(10L);
        meme.setTexto("Funny meme");

        when(excuseService.getRandomMeme(null)).thenReturn(meme);

        mockMvc.perform(get("/api/excuses/meme"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id", is(10)))
            .andExpect(jsonPath("$.texto", is("Funny meme")));
    }

    @Test
    void getLaw_returnsLaw() throws Exception {
        LawDTO law = new LawDTO();
        law.setId(20L);
        law.setNombre("Law X");
        law.setTexto("Law text");

        when(excuseService.getRandomLaw()).thenReturn(law);

        mockMvc.perform(get("/api/excuses/law"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id", is(20)))
            .andExpect(jsonPath("$.nombre", is("Law X")));
    }

    @Test
    void getDaily_returnsDailyExcuse() throws Exception {
        ExcuseResponse resp = ExcuseResponse.builder()
            .id("5")
            .texto("Daily excuse")
            .build();

        when(excuseService.generateDaily(false, false, null)).thenReturn(resp);

        mockMvc.perform(get("/api/excuses/daily"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id", is("5")));
    }

    @Test
    void getUltra_returnsUltra() throws Exception {
        ExcuseResponse resp = ExcuseResponse.builder()
            .id("7")
            .texto("Ultra excuse")
            .variante("ULTRA")
            .build();

        when(excuseService.generateUltra(null, null)).thenReturn(resp);

        mockMvc.perform(get("/api/excuses/ultra"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.variante", is("ULTRA")));
    }
}
