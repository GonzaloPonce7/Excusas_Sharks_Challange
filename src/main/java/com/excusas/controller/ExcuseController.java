package com.excusas.controller;

import com.excusas.dto.ExcuseResponse;
import com.excusas.dto.HealthResponse;
import com.excusas.dto.LawDTO;
import com.excusas.dto.MemeDTO;
import com.excusas.service.ExcuseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/excuses")
@RequiredArgsConstructor
@Tag(name = "Excuses", description = "Generación de excusas tech")
public class ExcuseController {

    private final ExcuseService excuseService;

    @GetMapping("/random")
    @Operation(summary = "Generar una excusa aleatoria",
            description = "Genera una excusa combinando fragmentos aleatorios con opciones de meme y ley")
    public ResponseEntity<ExcuseResponse> getRandom(
            @Parameter(description = "Seed para reproducibilidad (opcional)")
            @RequestParam(required = false) Long seed,
            @Parameter(description = "Incluir un meme en la excusa")
            @RequestParam(defaultValue = "false") boolean meme,
            @Parameter(description = "Incluir una ley en la excusa")
            @RequestParam(defaultValue = "false") boolean ley,
            @Parameter(description = "Filtrar por rol (opcional)")
            @RequestParam(required = false) String rol) {

        ExcuseResponse excuse = excuseService.generateRandom(seed, meme, ley, rol);
        return ResponseEntity.ok(excuse);
    }

    @GetMapping("/role/{rol}")
    @Operation(summary = "Generar excusa para un rol específico",
            description = "Genera una excusa adaptada para un rol (dev, qa, devops, pm, etc.)")
    public ResponseEntity<ExcuseResponse> getByRole(
            @PathVariable String rol,
            @Parameter(description = "Seed para reproducibilidad (opcional)")
            @RequestParam(required = false) Long seed,
            @Parameter(description = "Incluir un meme en la excusa")
            @RequestParam(defaultValue = "false") boolean meme,
            @Parameter(description = "Incluir una ley en la excusa")
            @RequestParam(defaultValue = "false") boolean ley) {

        ExcuseResponse excuse = excuseService.generateByRole(rol, seed, meme, ley);
        return ResponseEntity.ok(excuse);
    }

    @GetMapping("/daily")
    @Operation(summary = "Obtener la excusa del día",
            description = "Retorna la misma excusa para todo el día basada en la fecha actual")
    public ResponseEntity<ExcuseResponse> getDaily(
            @Parameter(description = "Incluir un meme en la excusa")
            @RequestParam(defaultValue = "false") boolean meme,
            @Parameter(description = "Incluir una ley en la excusa")
            @RequestParam(defaultValue = "false") boolean ley,
            @Parameter(description = "Filtrar por rol (opcional)")
            @RequestParam(required = false) String rol) {

        ExcuseResponse excuse = excuseService.generateDaily(meme, ley, rol);
        return ResponseEntity.ok(excuse);
    }

    @GetMapping("/meme")
    @Operation(summary = "Obtener un meme aleatorio")
    public ResponseEntity<MemeDTO> getMeme() {
        MemeDTO meme = excuseService.getRandomMeme(null);
        if (meme != null) {
            return ResponseEntity.ok(meme);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/law")
    @Operation(summary = "Obtener una ley/axioma aleatoria")
    public ResponseEntity<LawDTO> getLaw() {
        LawDTO law = excuseService.getRandomLaw();
        if (law != null) {
            return ResponseEntity.ok(law);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/ultra")
    @Operation(summary = "Generar una excusa ULTRA",
            description = "Excusa con todo: fragmentos + meme + ley + justificación")
    public ResponseEntity<ExcuseResponse> getUltra(
            @Parameter(description = "Seed para reproducibilidad (opcional)")
            @RequestParam(required = false) Long seed,
            @Parameter(description = "Filtrar por rol (opcional)")
            @RequestParam(required = false) String rol) {

        ExcuseResponse excuse = excuseService.generateUltra(seed, rol);
        return ResponseEntity.ok(excuse);
    }
}
