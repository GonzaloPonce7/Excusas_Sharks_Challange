package com.excusas.service;

import com.excusas.dto.MemeDTO;
import com.excusas.model.Meme;
import com.excusas.repository.MemeRepository;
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

class MemeServiceTest {

    @Mock
    private MemeRepository memeRepository;

    @InjectMocks
    private MemeService memeService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateMeme() {
        // Arrange
        Meme meme = Meme.builder()
                .id(1L)
                .texto("Esto es un meme")
                .url("https://example.com/meme.jpg")
                .roleId(null)
                .tags("humor,dev")
                .build();

        when(memeRepository.save(any(Meme.class))).thenReturn(meme);

        // Act
        MemeDTO result = memeService.create(meme);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Esto es un meme", result.getTexto());
        verify(memeRepository).save(any(Meme.class));
    }

    @Test
    void testFindAllMemes() {
        // Arrange
        List<Meme> memes = Arrays.asList(
                Meme.builder().id(1L).texto("Meme 1").url("url1").build(),
                Meme.builder().id(2L).texto("Meme 2").url("url2").build()
        );

        when(memeRepository.findAll()).thenReturn(memes);

        // Act
        List<MemeDTO> result = memeService.findAll();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
    }

    @Test
    void testFindMemeById() {
        // Arrange
        Meme meme = Meme.builder()
                .id(1L)
                .texto("Test Meme")
                .url("https://example.com")
                .build();

        when(memeRepository.findById(1L)).thenReturn(Optional.of(meme));

        // Act
        Optional<MemeDTO> result = memeService.findById(1L);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
    }

    @Test
    void testUpdateMeme() {
        // Arrange
        Meme existing = Meme.builder()
                .id(1L)
                .texto("Old meme")
                .url("old-url")
                .build();

        Meme updated = Meme.builder()
                .id(1L)
                .texto("New meme")
                .url("new-url")
                .build();

        when(memeRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(memeRepository.save(any(Meme.class))).thenReturn(updated);

        // Act
        MemeDTO result = memeService.update(1L, updated);

        // Assert
        assertNotNull(result);
        assertEquals("New meme", result.getTexto());
    }

    @Test
    void testDeleteMeme() {
        // Act
        memeService.deleteById(1L);

        // Assert
        verify(memeRepository).deleteById(1L);
    }

    @Test
    void testFindMemeByIdNotFound() {
        // Arrange
        when(memeRepository.findById(999L)).thenReturn(Optional.empty());

        // Act
        Optional<MemeDTO> result = memeService.findById(999L);

        // Assert
        assertFalse(result.isPresent());
    }
}
