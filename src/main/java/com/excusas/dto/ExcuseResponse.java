package com.excusas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExcuseResponse {
    private String id;
    private String texto;
    private FragmentDTO contexto;
    private FragmentDTO causa;
    private FragmentDTO consecuencia;
    private FragmentDTO recomendacion;
    private MemeDTO meme;
    private LawDTO ley;
    private Long seed;
    private String variante;
    private String justificacion;
}
