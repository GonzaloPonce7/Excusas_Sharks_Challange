package com.excusas.service;

import com.excusas.dto.LawDTO;
import com.excusas.model.Law;
import com.excusas.repository.LawRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LawService {

    private final LawRepository lawRepository;

    public LawDTO create(Law law) {
        Law saved = lawRepository.save(law);
        return mapToDTO(saved);
    }

    public List<LawDTO> findAll() {
        return lawRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public Optional<LawDTO> findById(Long id) {
        return lawRepository.findById(id)
                .map(this::mapToDTO);
    }

    public LawDTO update(Long id, Law law) {
        return lawRepository.findById(id)
                .map(existing -> {
                    existing.setNombre(law.getNombre());
                    existing.setTexto(law.getTexto());
                    existing.setFuente(law.getFuente());
                    existing.setTags(law.getTags());
                    return lawRepository.save(existing);
                })
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Law not found: " + id));
    }

    public void deleteById(Long id) {
        lawRepository.deleteById(id);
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
