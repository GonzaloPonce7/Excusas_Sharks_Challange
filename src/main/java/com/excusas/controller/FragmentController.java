package com.excusas.controller;

import com.excusas.dto.FragmentDTO;
import com.excusas.model.Fragment;
import com.excusas.service.FragmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fragments")
@RequiredArgsConstructor
@Tag(name = "Fragments", description = "Gestión de fragmentos de excusas")
public class FragmentController {

    private final FragmentService fragmentService;

    @PostMapping
    @Operation(summary = "Crear un nuevo fragmento")
    public ResponseEntity<FragmentDTO> create(@RequestBody Fragment fragment) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(fragmentService.create(fragment));
    }

    @GetMapping
    @Operation(summary = "Obtener todos los fragmentos o filtrar por tipo")
    public ResponseEntity<List<FragmentDTO>> getAll(
            @RequestParam(required = false) String tipo) {
        List<FragmentDTO> fragments;
        if (tipo != null && !tipo.isEmpty()) {
            fragments = fragmentService.findByTipo(Fragment.TipoFragment.valueOf(tipo));
        } else {
            fragments = fragmentService.findAll();
        }
        return ResponseEntity.ok(fragments);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un fragmento por ID")
    public ResponseEntity<FragmentDTO> getById(@PathVariable Long id) {
        return fragmentService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un fragmento")
    public ResponseEntity<FragmentDTO> update(@PathVariable Long id, @RequestBody Fragment fragment) {
        try {
            return ResponseEntity.ok(fragmentService.update(id, fragment));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un fragmento")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        fragmentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
