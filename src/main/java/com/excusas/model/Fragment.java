package com.excusas.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "fragments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Fragment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoFragment tipo;

    @Column(nullable = false, length = 500)
    private String texto;

    @Column(name = "role_id")
    private Long roleId;

    public enum TipoFragment {
        CONTEXTO,
        CAUSA,
        CONSECUENCIA,
        RECOMENDACION
    }
}
