package com.excusas.application.usecase;

import com.excusas.domain.ports.out.LawRepositoryPort;
import com.excusas.dto.LawDTO;
import com.excusas.model.Law;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

class GetRandomLawUseCaseTest {

    private LawRepositoryPort lawRepositoryPort;
    private GetRandomLawUseCase useCase;

    @BeforeEach
    void setUp() {
        lawRepositoryPort = Mockito.mock(LawRepositoryPort.class);
        useCase = new GetRandomLawUseCase(lawRepositoryPort);
    }

    @Test
    void execute_returnsLawDTO_whenRepositoryHasLaws() {
        Law l1 = Law.builder().id(1L).nombre("Ley A").texto("Texto A").build();
        Law l2 = Law.builder().id(2L).nombre("Ley B").texto("Texto B").build();
        List<Law> list = Arrays.asList(l1, l2);

        when(lawRepositoryPort.findAllLaws()).thenReturn(list);

        Optional<LawDTO> res = useCase.execute();

        assertThat(res).isPresent();
        assertThat(res.get().getNombre()).isIn("Ley A", "Ley B");
    }

    @Test
    void execute_returnsEmpty_whenNoLaws() {
        when(lawRepositoryPort.findAllLaws()).thenReturn(Arrays.asList());

        Optional<LawDTO> res = useCase.execute();

        assertThat(res).isEmpty();
    }
}
