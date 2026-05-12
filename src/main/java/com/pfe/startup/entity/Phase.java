package com.pfe.startup.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Phase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int numero;

    private String mois;

    private String titre;

    private String icone;

    @Column(length = 2000)
    private String description;

    private String couleur;
}