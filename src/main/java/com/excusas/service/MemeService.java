package com.excusas.service;

import com.excusas.dto.MemeDTO;
import com.excusas.model.Meme;
import com.excusas.repository.MemeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MemeService {

    private final MemeRepository memeRepository;

    public MemeDTO create(Meme meme) {
        Meme saved = memeRepository.save(meme);
        return mapToDTO(saved);
    }

    public List<MemeDTO> findAll() {
        return memeRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<MemeDTO> findByRoleId(Long roleId) {
        return memeRepository.findByRoleId(roleId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public Optional<MemeDTO> findById(Long id) {
        return memeRepository.findById(id)
                .map(this::mapToDTO);
    }

    public MemeDTO update(Long id, Meme meme) {
        return memeRepository.findById(id)
                .map(existing -> {
                    existing.setTexto(meme.getTexto());
                    existing.setUrl(meme.getUrl());
                    existing.setRoleId(meme.getRoleId());
                    existing.setTags(meme.getTags());
                    return memeRepository.save(existing);
                })
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Meme not found: " + id));
    }

    public void deleteById(Long id) {
        memeRepository.deleteById(id);
    }

    private MemeDTO mapToDTO(Meme meme) {
        return MemeDTO.builder()
                .id(meme.getId())
                .texto(meme.getTexto())
                .url(meme.getUrl())
                .roleId(meme.getRoleId())
                .tags(meme.getTags())
                .build();
    }
}
