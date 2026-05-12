package com.pfe.startup.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name = "document")
public class Document {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String nom, type, taille, chemin, statut;
    @ManyToOne @JoinColumn(name = "startup_id") private Startup startup;
    @ManyToOne @JoinColumn(name = "incubateur_id") private Incubateur incubateur;
    @Column(updatable=false) private LocalDateTime uploadedAt;
    @PrePersist public void pp(){ uploadedAt=LocalDateTime.now(); }

    public static DocumentBuilder builder(){ return new DocumentBuilder(); }
    public static class DocumentBuilder {
        private String nom,type,taille,chemin,statut; private Startup startup; private Incubateur incubateur;
        public DocumentBuilder nom(String v){nom=v;return this;} public DocumentBuilder type(String v){type=v;return this;}
        public DocumentBuilder taille(String v){taille=v;return this;} public DocumentBuilder chemin(String v){chemin=v;return this;}
        public DocumentBuilder statut(String v){statut=v;return this;} public DocumentBuilder startup(Startup v){startup=v;return this;}
        public DocumentBuilder incubateur(Incubateur v){incubateur=v;return this;}
        public Document build(){Document d=new Document();d.nom=nom;d.type=type;d.taille=taille;d.chemin=chemin;d.statut=statut;d.startup=startup;d.incubateur=incubateur;return d;}
    }
    public Long getId(){return id;} public String getNom(){return nom;} public String getType(){return type;}
    public String getTaille(){return taille;} public String getChemin(){return chemin;} public String getStatut(){return statut;}
    public Startup getStartup(){return startup;} public Incubateur getIncubateur(){return incubateur;}
    public LocalDateTime getUploadedAt(){return uploadedAt;}
    public void setStatut(String v){statut=v;} public void setNom(String v){nom=v;}
}