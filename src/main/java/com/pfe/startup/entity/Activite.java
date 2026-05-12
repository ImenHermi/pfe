package com.pfe.startup.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name = "activite")
public class Activite {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String texte, type, couleur;
    @ManyToOne @JoinColumn(name = "incubateur_id") private Incubateur incubateur;
    @Column(updatable=false) private LocalDateTime createdAt;
    @PrePersist public void pp(){ createdAt=LocalDateTime.now(); }

    public static ActiviteBuilder builder(){ return new ActiviteBuilder(); }
    public static class ActiviteBuilder {
        private String texte,type,couleur; private Incubateur incubateur;
        public ActiviteBuilder texte(String v){texte=v;return this;} public ActiviteBuilder type(String v){type=v;return this;}
        public ActiviteBuilder couleur(String v){couleur=v;return this;} public ActiviteBuilder incubateur(Incubateur v){incubateur=v;return this;}
        public Activite build(){Activite a=new Activite();a.texte=texte;a.type=type;a.couleur=couleur;a.incubateur=incubateur;return a;}
    }
    public Long getId(){return id;} public String getTexte(){return texte;} public String getType(){return type;}
    public String getCouleur(){return couleur;} public Incubateur getIncubateur(){return incubateur;}
    public LocalDateTime getCreatedAt(){return createdAt;}
}