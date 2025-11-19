package com.excusas.service;

import com.excusas.model.Fragment.TipoFragment;
import com.excusas.repository.FragmentRepository;
import com.excusas.repository.LawRepository;
import com.excusas.repository.MemeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ExcuseServiceEdgeCasesTest {

    private FragmentRepository fragmentRepository;
    private MemeRepository memeRepository;
    private LawRepository lawRepository;
    private ExcuseService excuseService;

    @BeforeEach
    void setup() {
        fragmentRepository = mock(FragmentRepository.class);
        memeRepository = mock(MemeRepository.class);
        lawRepository = mock(LawRepository.class);
        excuseService = new ExcuseService(fragmentRepository, memeRepository, lawRepository);
    }

    @Test
    void generateRandom_missingFragments_throws() {
        // All fragment lists empty -> should throw RuntimeException
        when(fragmentRepository.findByTipo(TipoFragment.CONTEXTO)).thenReturn(Collections.emptyList());
        when(fragmentRepository.findByTipo(TipoFragment.CAUSA)).thenReturn(Collections.emptyList());
        when(fragmentRepository.findByTipo(TipoFragment.CONSECUENCIA)).thenReturn(Collections.emptyList());
        when(fragmentRepository.findByTipo(TipoFragment.RECOMENDACION)).thenReturn(Collections.emptyList());

        assertThatThrownBy(() -> excuseService.generateRandom(null, false, false, null))
                .isInstanceOf(RuntimeException.class);
    }

    @Test
    void getRandomMeme_emptyList_returnsNull() {
        when(memeRepository.findAll()).thenReturn(Collections.emptyList());

        assertThat(excuseService.getRandomMeme(null)).isNull();
    }

    @Test
    void getRandomLaw_emptyList_returnsNull() {
        when(lawRepository.findAll()).thenReturn(Collections.emptyList());

        assertThat(excuseService.getRandomLaw()).isNull();
    }
}
