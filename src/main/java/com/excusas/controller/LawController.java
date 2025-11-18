package com.excusas.controller;

import com.excusas.dto.LawDTO;
import com.excusas.model.Law;
import com.excusas.service.LawService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/laws")
@RequiredArgsConstructor
@Tag(name = "Laws", description = "Gestión de leyes y axiomas tech")
public class LawController {

    private final LawService lawService;

    @PostMapping
    @Operation(summary = "Crear una nueva ley/axioma")
    public ResponseEntity<LawDTO> create(@RequestBody Law law) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(lawService.create(law));
    }

    @GetMapping
    @Operation(summary = "Obtener todas las leyes/axiomas")
    public ResponseEntity<List<LawDTO>> getAll() {
        return ResponseEntity.ok(lawService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener una ley/axioma por ID")
    public ResponseEntity<LawDTO> getById(@PathVariable Long id) {
        return lawService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar una ley/axioma")
    public ResponseEntity<LawDTO> update(@PathVariable Long id, @RequestBody Law law) {
        try {
            return ResponseEntity.ok(lawService.update(id, law));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar una ley/axioma")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        lawService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
