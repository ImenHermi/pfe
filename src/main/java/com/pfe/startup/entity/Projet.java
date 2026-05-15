package com.pfe.startup.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "projets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Projet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String phasetitre;

    private String fichierNom;

    private String fichierPath;

    private String statut;

    @Column(length = 3000)
    private String commentaire;

    private LocalDateTime soumisLe;

    @ManyToOne
    @JoinColumn(name = "startup_id")
    private Startup startup;
}