package com.excusas.infrastructure.persistence;

import com.excusas.domain.ports.out.LawRepositoryPort;
import com.excusas.model.Law;
import com.excusas.repository.LawRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class LawRepositoryAdapter implements LawRepositoryPort {

    private final LawRepository lawRepository;

    @Override
    public List<Law> findAllLaws() {
        return lawRepository.findAll();
    }

    @Override
    public Optional<Law> findById(Long id) {
        return lawRepository.findById(id);
    }
}
