package com.excusas.domain.ports.out;

import com.excusas.model.Law;

import java.util.List;
import java.util.Optional;

/**
 * Port para obtener Laws desde la capa de dominio hacia adapters.
 */
public interface LawRepositoryPort {
    List<Law> findAllLaws();

    Optional<Law> findById(Long id);
}
