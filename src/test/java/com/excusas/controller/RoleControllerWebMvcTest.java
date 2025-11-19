package com.excusas.controller;

import com.excusas.dto.RoleDTO;
import com.excusas.service.RoleService;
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

@WebMvcTest(RoleController.class)
class RoleControllerWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RoleService roleService;

    @Test
    void getAll_returnsList() throws Exception {
        RoleDTO dto = new RoleDTO();
        dto.setId(1L);
        dto.setNombre("Dev");

        when(roleService.findAll()).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/roles"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].nombre", is("Dev")));
    }

    @Test
    void getById_returnsItem() throws Exception {
        RoleDTO dto = new RoleDTO();
        dto.setId(2L);
        dto.setNombre("QA");

        when(roleService.findById(2L)).thenReturn(java.util.Optional.of(dto));

        mockMvc.perform(get("/api/roles/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(2)))
                .andExpect(jsonPath("$.nombre", is("QA")));
    }
}
