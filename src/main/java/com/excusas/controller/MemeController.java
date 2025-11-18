package com.excusas.controller;

import com.excusas.dto.MemeDTO;
import com.excusas.model.Meme;
import com.excusas.service.MemeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/memes")
@RequiredArgsConstructor
@Tag(name = "Memes", description = "Gestión de memes tech")
public class MemeController {

    private final MemeService memeService;

    @PostMapping
    @Operation(summary = "Crear un nuevo meme")
    public ResponseEntity<MemeDTO> create(@RequestBody Meme meme) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(memeService.create(meme));
    }

    @GetMapping
    @Operation(summary = "Obtener todos los memes")
    public ResponseEntity<List<MemeDTO>> getAll() {
        return ResponseEntity.ok(memeService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener un meme por ID")
    public ResponseEntity<MemeDTO> getById(@PathVariable Long id) {
        return memeService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar un meme")
    public ResponseEntity<MemeDTO> update(@PathVariable Long id, @RequestBody Meme meme) {
        try {
            return ResponseEntity.ok(memeService.update(id, meme));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar un meme")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        memeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
