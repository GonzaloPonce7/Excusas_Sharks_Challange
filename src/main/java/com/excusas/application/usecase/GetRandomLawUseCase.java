package com.excusas.application.usecase;

import com.excusas.domain.ports.out.LawRepositoryPort;
import com.excusas.dto.LawDTO;
import com.excusas.model.Law;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class GetRandomLawUseCase {

    private final LawRepositoryPort lawRepositoryPort;
    private final Random random = new Random();

    /**
     * Devuelve una ley aleatoria mapeada a DTO si existe.
     */
    public Optional<LawDTO> execute() {
        List<Law> laws = lawRepositoryPort.findAllLaws();
        if (laws == null || laws.isEmpty()) {
            return Optional.empty();
        }

        Law chosen = laws.get(random.nextInt(laws.size()));
        return Optional.of(mapToDTO(chosen));
    }

    private LawDTO mapToDTO(Law law) {
        return LawDTO.builder()
                .id(law.getId())
                .nombre(law.getNombre())
                .texto(law.getTexto())
                .fuente(law.getFuente())
                .tags(law.getTags())
                .build();
    }
}
