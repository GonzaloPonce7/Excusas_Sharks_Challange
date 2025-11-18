package com.excusas.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "laws")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Law {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 500)
    private String texto;

    @Column(length = 200)
    private String fuente;

    @Column(length = 200)
    private String tags;
}
