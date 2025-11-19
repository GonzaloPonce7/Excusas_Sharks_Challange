package com.excusas.service;

import com.excusas.dto.ExcuseResponse;
import com.excusas.model.Fragment;
import com.excusas.model.Law;
import com.excusas.model.Meme;
import com.excusas.model.Fragment.TipoFragment;
import com.excusas.repository.FragmentRepository;
import com.excusas.repository.LawRepository;
import com.excusas.repository.MemeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ExcuseServiceUnitTest {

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
    void generateRandom_withMemeAndLaw_returnsUltraAndContainsFragments() {
        // prepare fragments (one per tipo)
        Fragment contexto = new Fragment();
        contexto.setId(1L);
        contexto.setTexto("Contexto 1");
        contexto.setTipo(TipoFragment.CONTEXTO);

        Fragment causa = new Fragment();
        causa.setId(2L);
        causa.setTexto("Causa 2");
        causa.setTipo(TipoFragment.CAUSA);

        Fragment consecuencia = new Fragment();
        consecuencia.setId(3L);
        consecuencia.setTexto("Consecuencia 3");
        consecuencia.setTipo(TipoFragment.CONSECUENCIA);

        Fragment recomendacion = new Fragment();
        recomendacion.setId(4L);
        recomendacion.setTexto("Recomendacion 4");
        recomendacion.setTipo(TipoFragment.RECOMENDACION);

        when(fragmentRepository.findByTipo(TipoFragment.CONTEXTO)).thenReturn(List.of(contexto));
        when(fragmentRepository.findByTipo(TipoFragment.CAUSA)).thenReturn(List.of(causa));
        when(fragmentRepository.findByTipo(TipoFragment.CONSECUENCIA)).thenReturn(List.of(consecuencia));
        when(fragmentRepository.findByTipo(TipoFragment.RECOMENDACION)).thenReturn(List.of(recomendacion));

        // prepare meme and law
        Meme meme = new Meme();
        meme.setId(10L);
        meme.setTexto("Funny");

        Law law = new Law();
        law.setId(20L);
        law.setNombre("Ley X");
        law.setTexto("Texto ley");

        when(memeRepository.findAll()).thenReturn(List.of(meme));
        when(lawRepository.findAll()).thenReturn(List.of(law));

        // call with explicit seed to ensure reproducibility
        ExcuseResponse resp = excuseService.generateRandom(12345L, true, true, null);

        assertThat(resp).isNotNull();
        assertThat(resp.getVariante()).isEqualTo("ULTRA");
        assertThat(resp.getTexto()).contains("Contexto 1");
        assertThat(resp.getTexto()).contains("Causa 2");
        assertThat(resp.getTexto()).contains("Consecuencia 3");
        assertThat(resp.getTexto()).contains("Recomendacion 4");
        assertThat(resp.getMeme()).isNotNull();
        assertThat(resp.getLey()).isNotNull();
    }
}
