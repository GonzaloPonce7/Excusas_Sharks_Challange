package com.excusas.controller;package com.excusas.controller;



import org.junit.jupiter.api.Test;import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.mock.mockito.MockBean;import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.test.web.servlet.MockMvc;import org.springframework.test.web.servlet.MockMvc;



import com.excusas.dto.FragmentDTO;import com.excusas.dto.FragmentDTO;

import com.excusas.service.FragmentService;import com.excusas.model.Fragment.TipoFragment;

import com.excusas.service.FragmentService;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.hamcrest.Matchers.*;import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import static org.mockito.Mockito.*;import static org.hamcrest.Matchers.*;

import static org.mockito.Mockito.*;

import java.util.Arrays;

import java.util.List;import java.util.Arrays;

import java.util.Optional;import java.util.List;



@WebMvcTest(FragmentController.class)@WebMvcTest(FragmentController.class)

class FragmentControllerTest {class FragmentControllerTest {



    @Autowired    @Autowired

    private MockMvc mockMvc;    private MockMvc mockMvc;



    @MockBean    @MockBean

    private FragmentService fragmentService;    private FragmentService fragmentService;



    @Test    @Test

    void testGetAllFragments() throws Exception {    void testGetAllFragments() throws Exception {

        List<FragmentDTO> fragments = Arrays.asList(        List<FragmentDTO> fragments = Arrays.asList(

            FragmentDTO.builder().id(1L).texto("Fragment 1").tipo("CONTEXTO").build(),            FragmentDTO.builder().id(1L).texto("Fragment 1").tipo(TipoFragment.CONTEXTO).build(),

            FragmentDTO.builder().id(2L).texto("Fragment 2").tipo("CAUSA").build()            FragmentDTO.builder().id(2L).texto("Fragment 2").tipo(TipoFragment.CAUSA).build()

        );        );



        when(fragmentService.findAll()).thenReturn(fragments);        when(fragmentService.findAll()).thenReturn(fragments);



        mockMvc.perform(get("/api/fragments"))        mockMvc.perform(get("/api/fragments"))

            .andExpect(status().isOk())            .andExpect(status().isOk())

            .andExpect(jsonPath("$", hasSize(2)))            .andExpect(jsonPath("$", hasSize(2)))

            .andExpect(jsonPath("$[0].id", notNullValue()));            .andExpect(jsonPath("$[0].id", notNullValue()));

    }    }



    @Test    @Test

    void testGetFragmentById() throws Exception {    void testGetFragmentById() throws Exception {

        FragmentDTO fragment = FragmentDTO.builder()        FragmentDTO fragment = FragmentDTO.builder()

            .id(1L)            .id(1L)

            .texto("Test fragment")            .texto("Test fragment")

            .tipo("CONTEXTO")            .tipo(TipoFragment.CONTEXTO)

            .build();            .build();



        when(fragmentService.findById(1L)).thenReturn(Optional.of(fragment));        when(fragmentService.findById(1L)).thenReturn(fragment);



        mockMvc.perform(get("/api/fragments/1"))        mockMvc.perform(get("/api/fragments/1"))

            .andExpect(status().isOk())            .andExpect(status().isOk())

            .andExpect(jsonPath("$.id", equalTo(1)))            .andExpect(jsonPath("$.id", equalTo(1)))

            .andExpect(jsonPath("$.texto", notNullValue()));            .andExpect(jsonPath("$.texto", notNullValue()));

    }    }



    @Test    @Test

    void testGetFragmentByIdNotFound() throws Exception {    void testGetFragmentByIdNotFound() throws Exception {

        when(fragmentService.findById(999L)).thenReturn(Optional.empty());        when(fragmentService.findById(999L)).thenReturn(null);



        mockMvc.perform(get("/api/fragments/999"))        mockMvc.perform(get("/api/fragments/999"))

            .andExpect(status().isNotFound());            .andExpect(status().isNotFound());

    }    }

}}

