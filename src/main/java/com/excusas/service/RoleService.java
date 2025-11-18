package com.excusas.service;

import com.excusas.dto.RoleDTO;
import com.excusas.model.Role;
import com.excusas.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleDTO create(Role role) {
        Role saved = roleRepository.save(role);
        return mapToDTO(saved);
    }

    public List<RoleDTO> findAll() {
        return roleRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public Optional<RoleDTO> findById(Long id) {
        return roleRepository.findById(id)
                .map(this::mapToDTO);
    }

    public Optional<RoleDTO> findByNombre(String nombre) {
        return roleRepository.findByNombre(nombre)
                .map(this::mapToDTO);
    }

    public RoleDTO update(Long id, Role role) {
        return roleRepository.findById(id)
                .map(existing -> {
                    existing.setNombre(role.getNombre());
                    existing.setDescripcion(role.getDescripcion());
                    return roleRepository.save(existing);
                })
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Role not found: " + id));
    }

    public void deleteById(Long id) {
        roleRepository.deleteById(id);
    }

    private RoleDTO mapToDTO(Role role) {
        return RoleDTO.builder()
                .id(role.getId())
                .nombre(role.getNombre())
                .descripcion(role.getDescripcion())
                .build();
    }
}
