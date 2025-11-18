package com.excusas.service;

import com.excusas.dto.FragmentDTO;
import com.excusas.model.Fragment;
import com.excusas.model.Fragment.TipoFragment;
import com.excusas.repository.FragmentRepository;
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

class FragmentServiceTest {

    @Mock
    private FragmentRepository fragmentRepository;

    @InjectMocks
    private FragmentService fragmentService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateFragment() {
        // Arrange
        Fragment fragment = Fragment.builder()
                .id(1L)
                .tipo(TipoFragment.CONTEXTO)
                .texto("Test context")
                .roleId(null)
                .build();

        when(fragmentRepository.save(any(Fragment.class))).thenReturn(fragment);

        // Act
        FragmentDTO result = fragmentService.create(fragment);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("CONTEXTO", result.getTipo());
        assertEquals("Test context", result.getTexto());
        verify(fragmentRepository).save(any(Fragment.class));
    }

    @Test
    void testFindAllFragments() {
        // Arrange
        List<Fragment> fragments = Arrays.asList(
                Fragment.builder().id(1L).tipo(TipoFragment.CONTEXTO).texto("Contexto 1").build(),
                Fragment.builder().id(2L).tipo(TipoFragment.CAUSA).texto("Causa 1").build()
        );

        when(fragmentRepository.findAll()).thenReturn(fragments);

        // Act
        List<FragmentDTO> result = fragmentService.findAll();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("CONTEXTO", result.get(0).getTipo());
    }

    @Test
    void testFindFragmentById() {
        // Arrange
        Fragment fragment = Fragment.builder()
                .id(1L)
                .tipo(TipoFragment.CONTEXTO)
                .texto("Test")
                .build();

        when(fragmentRepository.findById(1L)).thenReturn(Optional.of(fragment));

        // Act
        Optional<FragmentDTO> result = fragmentService.findById(1L);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
    }

    @Test
    void testFindFragmentByIdNotFound() {
        // Arrange
        when(fragmentRepository.findById(999L)).thenReturn(Optional.empty());

        // Act
        Optional<FragmentDTO> result = fragmentService.findById(999L);

        // Assert
        assertFalse(result.isPresent());
    }

    @Test
    void testFindByTipo() {
        // Arrange
        List<Fragment> contextos = Arrays.asList(
                Fragment.builder().id(1L).tipo(TipoFragment.CONTEXTO).texto("Ctx 1").build(),
                Fragment.builder().id(2L).tipo(TipoFragment.CONTEXTO).texto("Ctx 2").build()
        );

        when(fragmentRepository.findByTipo(TipoFragment.CONTEXTO)).thenReturn(contextos);

        // Act
        List<FragmentDTO> result = fragmentService.findByTipo(TipoFragment.CONTEXTO);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(f -> "CONTEXTO".equals(f.getTipo())));
    }

    @Test
    void testUpdateFragment() {
        // Arrange
        Fragment existing = Fragment.builder()
                .id(1L)
                .tipo(TipoFragment.CONTEXTO)
                .texto("Old text")
                .build();

        Fragment updated = Fragment.builder()
                .id(1L)
                .tipo(TipoFragment.CONTEXTO)
                .texto("New text")
                .build();

        when(fragmentRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(fragmentRepository.save(any(Fragment.class))).thenReturn(updated);

        // Act
        FragmentDTO result = fragmentService.update(1L, updated);

        // Assert
        assertNotNull(result);
        assertEquals("New text", result.getTexto());
        verify(fragmentRepository).save(any(Fragment.class));
    }

    @Test
    void testUpdateFragmentNotFound() {
        // Arrange
        when(fragmentRepository.findById(999L)).thenReturn(Optional.empty());

        Fragment fragment = Fragment.builder()
                .tipo(TipoFragment.CONTEXTO)
                .texto("Test")
                .build();

        // Act & Assert
        assertThrows(RuntimeException.class, () -> fragmentService.update(999L, fragment));
    }

    @Test
    void testDeleteFragment() {
        // Act
        fragmentService.deleteById(1L);

        // Assert
        verify(fragmentRepository).deleteById(1L);
    }
}
