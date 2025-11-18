package com.excusas.service;

import com.excusas.dto.RoleDTO;
import com.excusas.model.Role;
import com.excusas.repository.RoleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class RoleServiceTest {

    @Mock
    private RoleRepository roleRepository;

    @InjectMocks
    private RoleService roleService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateRole() {
        // Arrange
        Role role = Role.builder()
                .id(1L)
                .nombre("Developer")
                .descripcion("Desarrollador de software")
                .build();

        when(roleRepository.save(any(Role.class))).thenReturn(role);

        // Act
        RoleDTO result = roleService.create(role);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Developer", result.getNombre());
        verify(roleRepository).save(any(Role.class));
    }

    @Test
    void testFindAllRoles() {
        // Arrange
        List<Role> roles = Arrays.asList(
                Role.builder().id(1L).nombre("Dev").descripcion("Dev role").build(),
                Role.builder().id(2L).nombre("QA").descripcion("QA role").build(),
                Role.builder().id(3L).nombre("DevOps").descripcion("DevOps role").build()
        );

        when(roleRepository.findAll()).thenReturn(roles);

        // Act
        List<RoleDTO> result = roleService.findAll();

        // Assert
        assertNotNull(result);
        assertEquals(3, result.size());
    }

    @Test
    void testFindRoleById() {
        // Arrange
        Role role = Role.builder()
                .id(1L)
                .nombre("Test Role")
                .descripcion("Test description")
                .build();

        when(roleRepository.findById(1L)).thenReturn(Optional.of(role));

        // Act
        Optional<RoleDTO> result = roleService.findById(1L);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
        assertEquals("Test Role", result.get().getNombre());
    }

    @Test
    void testFindRoleByIdNotFound() {
        // Arrange
        when(roleRepository.findById(999L)).thenReturn(Optional.empty());

        // Act
        Optional<RoleDTO> result = roleService.findById(999L);

        // Assert
        assertFalse(result.isPresent());
    }

    @Test
    void testFindByNombre() {
        // Arrange
        Role role = Role.builder()
                .id(1L)
                .nombre("Manager")
                .descripcion("Project manager")
                .build();

        when(roleRepository.findByNombre("Manager")).thenReturn(Optional.of(role));

        // Act
        Optional<RoleDTO> result = roleService.findByNombre("Manager");

        // Assert
        assertTrue(result.isPresent());
        assertEquals("Manager", result.get().getNombre());
    }

    @Test
    void testUpdateRole() {
        // Arrange
        Role existing = Role.builder()
                .id(1L)
                .nombre("Old Role")
                .descripcion("Old description")
                .build();

        Role updated = Role.builder()
                .id(1L)
                .nombre("New Role")
                .descripcion("New description")
                .build();

        when(roleRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(roleRepository.save(any(Role.class))).thenReturn(updated);

        // Act
        RoleDTO result = roleService.update(1L, updated);

        // Assert
        assertNotNull(result);
        assertEquals("New Role", result.getNombre());
        verify(roleRepository).save(any(Role.class));
    }

    @Test
    void testDeleteRole() {
        // Act
        roleService.deleteById(1L);

        // Assert
        verify(roleRepository).deleteById(1L);
    }
}
