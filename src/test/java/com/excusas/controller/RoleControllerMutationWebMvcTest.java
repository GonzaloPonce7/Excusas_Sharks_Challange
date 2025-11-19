package com.excusas.controller;

import com.excusas.dto.RoleDTO;
import com.excusas.model.Role;
import com.excusas.service.RoleService;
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

@WebMvcTest(RoleController.class)
class RoleControllerMutationWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RoleService roleService;

    @Test
    void create_returnsCreated() throws Exception {
        RoleDTO dto = new RoleDTO();
        dto.setId(11L);
        dto.setNombre("NewRole");

        when(roleService.create(any(Role.class))).thenReturn(dto);

        String body = "{\"nombre\":\"NewRole\"}";

        mockMvc.perform(post("/api/roles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", is(11)))
                .andExpect(jsonPath("$.nombre", is("NewRole")));
    }

    @Test
    void update_returnsOk() throws Exception {
        RoleDTO dto = new RoleDTO();
        dto.setId(3L);
        dto.setNombre("PM");

    when(roleService.update(org.mockito.ArgumentMatchers.eq(3L), any(Role.class))).thenReturn(dto);

        String body = "{\"nombre\":\"PM\"}";

        mockMvc.perform(put("/api/roles/3")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(3)))
                .andExpect(jsonPath("$.nombre", is("PM")));
    }

    @Test
    void delete_returnsNoContent() throws Exception {
        doNothing().when(roleService).deleteById(4L);

        mockMvc.perform(delete("/api/roles/4"))
                .andExpect(status().isNoContent());
    }
}
