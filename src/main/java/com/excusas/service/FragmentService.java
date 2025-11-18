package com.excusas.service;

import com.excusas.dto.FragmentDTO;
import com.excusas.model.Fragment;
import com.excusas.model.Fragment.TipoFragment;
import com.excusas.repository.FragmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FragmentService {

    private final FragmentRepository fragmentRepository;

    public FragmentDTO create(Fragment fragment) {
        Fragment saved = fragmentRepository.save(fragment);
        return mapToDTO(saved);
    }

    public List<FragmentDTO> findAll() {
        return fragmentRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<FragmentDTO> findByTipo(TipoFragment tipo) {
        return fragmentRepository.findByTipo(tipo)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<FragmentDTO> findByTipoAndRole(TipoFragment tipo, Long roleId) {
        return fragmentRepository.findByTipoAndRoleId(tipo, roleId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public Optional<FragmentDTO> findById(Long id) {
        return fragmentRepository.findById(id)
                .map(this::mapToDTO);
    }

    public FragmentDTO update(Long id, Fragment fragment) {
        return fragmentRepository.findById(id)
                .map(existing -> {
                    existing.setTipo(fragment.getTipo());
                    existing.setTexto(fragment.getTexto());
                    existing.setRoleId(fragment.getRoleId());
                    return fragmentRepository.save(existing);
                })
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Fragment not found: " + id));
    }

    public void deleteById(Long id) {
        fragmentRepository.deleteById(id);
    }

    private FragmentDTO mapToDTO(Fragment fragment) {
        return FragmentDTO.builder()
                .id(fragment.getId())
                .tipo(fragment.getTipo().name())
                .texto(fragment.getTexto())
                .roleId(fragment.getRoleId())
                .build();
    }
}
