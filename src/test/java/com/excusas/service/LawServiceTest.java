package com.excusas.service;

import com.excusas.dto.LawDTO;
import com.excusas.model.Law;
import com.excusas.repository.LawRepository;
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

class LawServiceTest {

    @Mock
    private LawRepository lawRepository;

    @InjectMocks
    private LawService lawService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateLaw() {
        // Arrange
        Law law = Law.builder()
                .id(1L)
                .nombre("Ley de Murphy")
                .texto("Si algo puede salir mal, saldrá mal")
                .fuente("Murphy")
                .tags("programming,humor")
                .build();

        when(lawRepository.save(any(Law.class))).thenReturn(law);

        // Act
        LawDTO result = lawService.create(law);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Ley de Murphy", result.getNombre());
        verify(lawRepository).save(any(Law.class));
    }

    @Test
    void testFindAllLaws() {
        // Arrange
        List<Law> laws = Arrays.asList(
                Law.builder().id(1L).nombre("Ley 1").texto("Texto 1").fuente("Fuente 1").build(),
                Law.builder().id(2L).nombre("Ley 2").texto("Texto 2").fuente("Fuente 2").build()
        );

        when(lawRepository.findAll()).thenReturn(laws);

        // Act
        List<LawDTO> result = lawService.findAll();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
    }

    @Test
    void testFindLawById() {
        // Arrange
        Law law = Law.builder()
                .id(1L)
                .nombre("Test Law")
                .texto("Test description")
                .fuente("Test source")
                .build();

        when(lawRepository.findById(1L)).thenReturn(Optional.of(law));

        // Act
        Optional<LawDTO> result = lawService.findById(1L);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
    }

    @Test
    void testFindLawByIdNotFound() {
        // Arrange
        when(lawRepository.findById(999L)).thenReturn(Optional.empty());

        // Act
        Optional<LawDTO> result = lawService.findById(999L);

        // Assert
        assertFalse(result.isPresent());
    }

    @Test
    void testUpdateLaw() {
        // Arrange
        Law existing = Law.builder()
                .id(1L)
                .nombre("Old Law")
                .texto("Old text")
                .fuente("Old source")
                .build();

        Law updated = Law.builder()
                .id(1L)
                .nombre("New Law")
                .texto("New text")
                .fuente("New source")
                .build();

        when(lawRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(lawRepository.save(any(Law.class))).thenReturn(updated);

        // Act
        LawDTO result = lawService.update(1L, updated);

        // Assert
        assertNotNull(result);
        assertEquals("New Law", result.getNombre());
        verify(lawRepository).save(any(Law.class));
    }

    @Test
    void testDeleteLaw() {
        // Act
        lawService.deleteById(1L);

        // Assert
        verify(lawRepository).deleteById(1L);
    }
}
