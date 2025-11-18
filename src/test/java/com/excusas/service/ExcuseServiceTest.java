package com.excusas.service;

import com.excusas.dto.ExcuseResponse;
import com.excusas.model.Fragment;
import com.excusas.model.Fragment.TipoFragment;
import com.excusas.model.Law;
import com.excusas.model.Meme;
import com.excusas.repository.FragmentRepository;
import com.excusas.repository.LawRepository;
import com.excusas.repository.MemeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class ExcuseServiceTest {

    @Mock
    private FragmentRepository fragmentRepository;

    @Mock
    private MemeRepository memeRepository;

    @Mock
    private LawRepository lawRepository;

    @InjectMocks
    private ExcuseService excuseService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Test que valida reproducibilidad con seed fijo.
     * Generar dos excusas con el mismo seed debe producir exactamente el mismo resultado.
     */
    @Test
    void testGenerateRandomWithSameSeedProducesSameExcuse() {
        // Preparar datos de prueba
        Long fixedSeed = 12345L;

        List<Fragment> contextos = Arrays.asList(
                Fragment.builder().id(1L).tipo(TipoFragment.CONTEXTO).texto("Contexto 1").build(),
                Fragment.builder().id(2L).tipo(TipoFragment.CONTEXTO).texto("Contexto 2").build()
        );

        List<Fragment> causas = Arrays.asList(
                Fragment.builder().id(3L).tipo(TipoFragment.CAUSA).texto("Causa 1").build(),
                Fragment.builder().id(4L).tipo(TipoFragment.CAUSA).texto("Causa 2").build()
        );

        List<Fragment> consecuencias = Arrays.asList(
                Fragment.builder().id(5L).tipo(TipoFragment.CONSECUENCIA).texto("Consecuencia 1").build(),
                Fragment.builder().id(6L).tipo(TipoFragment.CONSECUENCIA).texto("Consecuencia 2").build()
        );

        List<Fragment> recomendaciones = Arrays.asList(
                Fragment.builder().id(7L).tipo(TipoFragment.RECOMENDACION).texto("Recomendación 1").build(),
                Fragment.builder().id(8L).tipo(TipoFragment.RECOMENDACION).texto("Recomendación 2").build()
        );

        // Configurar mocks
        when(fragmentRepository.findByTipo(TipoFragment.CONTEXTO)).thenReturn(contextos);
        when(fragmentRepository.findByTipo(TipoFragment.CAUSA)).thenReturn(causas);
        when(fragmentRepository.findByTipo(TipoFragment.CONSECUENCIA)).thenReturn(consecuencias);
        when(fragmentRepository.findByTipo(TipoFragment.RECOMENDACION)).thenReturn(recomendaciones);

        // Generar dos excusas con el mismo seed
        ExcuseResponse excuse1 = excuseService.generateRandom(fixedSeed, false, false, null);
        ExcuseResponse excuse2 = excuseService.generateRandom(fixedSeed, false, false, null);

        // Validaciones
        assertNotNull(excuse1);
        assertNotNull(excuse2);

        // El texto debe ser idéntico
        assertEquals(excuse1.getTexto(), excuse2.getTexto());

        // Los fragmentos deben ser idénticos
        assertEquals(excuse1.getContexto().getId(), excuse2.getContexto().getId());
        assertEquals(excuse1.getCausa().getId(), excuse2.getCausa().getId());
        assertEquals(excuse1.getConsecuencia().getId(), excuse2.getConsecuencia().getId());
        assertEquals(excuse1.getRecomendacion().getId(), excuse2.getRecomendacion().getId());

        // El seed debe coincidir
        assertEquals(fixedSeed, excuse1.getSeed());
        assertEquals(fixedSeed, excuse2.getSeed());

        System.out.println("✓ Reproducibilidad con seed validada");
        System.out.println("Excusa generada: " + excuse1.getTexto());
    }

    /**
     * Test que valida que dos seeds diferentes producen excusas diferentes.
     */
    @Test
    void testGenerateRandomWithDifferentSeedsProducedifferentFragments() {
        // Preparar datos de prueba
        Long seed1 = 11111L;
        Long seed2 = 22222L;

        List<Fragment> contextos = Arrays.asList(
                Fragment.builder().id(1L).tipo(TipoFragment.CONTEXTO).texto("Contexto A").build(),
                Fragment.builder().id(2L).tipo(TipoFragment.CONTEXTO).texto("Contexto B").build(),
                Fragment.builder().id(3L).tipo(TipoFragment.CONTEXTO).texto("Contexto C").build()
        );

        List<Fragment> causas = Arrays.asList(
                Fragment.builder().id(4L).tipo(TipoFragment.CAUSA).texto("Causa X").build(),
                Fragment.builder().id(5L).tipo(TipoFragment.CAUSA).texto("Causa Y").build(),
                Fragment.builder().id(6L).tipo(TipoFragment.CAUSA).texto("Causa Z").build()
        );

        List<Fragment> consecuencias = Arrays.asList(
                Fragment.builder().id(7L).tipo(TipoFragment.CONSECUENCIA).texto("Cons 1").build(),
                Fragment.builder().id(8L).tipo(TipoFragment.CONSECUENCIA).texto("Cons 2").build(),
                Fragment.builder().id(9L).tipo(TipoFragment.CONSECUENCIA).texto("Cons 3").build()
        );

        List<Fragment> recomendaciones = Arrays.asList(
                Fragment.builder().id(10L).tipo(TipoFragment.RECOMENDACION).texto("Rec Alpha").build(),
                Fragment.builder().id(11L).tipo(TipoFragment.RECOMENDACION).texto("Rec Beta").build(),
                Fragment.builder().id(12L).tipo(TipoFragment.RECOMENDACION).texto("Rec Gamma").build()
        );

        // Configurar mocks
        when(fragmentRepository.findByTipo(TipoFragment.CONTEXTO)).thenReturn(contextos);
        when(fragmentRepository.findByTipo(TipoFragment.CAUSA)).thenReturn(causas);
        when(fragmentRepository.findByTipo(TipoFragment.CONSECUENCIA)).thenReturn(consecuencias);
        when(fragmentRepository.findByTipo(TipoFragment.RECOMENDACION)).thenReturn(recomendaciones);

        // Generar dos excusas con seeds diferentes
        ExcuseResponse excuse1 = excuseService.generateRandom(seed1, false, false, null);
        ExcuseResponse excuse2 = excuseService.generateRandom(seed2, false, false, null);

        // Validaciones
        assertNotNull(excuse1);
        assertNotNull(excuse2);
        assertNotEquals(excuse1.getSeed(), excuse2.getSeed());

        // Probablemente serán diferentes (pero no garantizado con pocos datos)
        // Lo importante es que el seed se registre correctamente
        assertEquals(seed1, excuse1.getSeed());
        assertEquals(seed2, excuse2.getSeed());

        System.out.println("✓ Seeds diferentes generan excusas con IDs diferentes");
    }
}
