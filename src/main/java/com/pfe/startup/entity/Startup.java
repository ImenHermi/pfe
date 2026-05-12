package com.pfe.startup.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name = "startup")
public class Startup {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String nom, fondateur, secteur, phase, statut, couleur, initiales, description;
    private Integer progress, aiScore;
    @ManyToOne @JoinColumn(name = "incubateur_id") private Incubateur incubateur;
    @Column(updatable=false) private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @PrePersist public void pp(){ createdAt=LocalDateTime.now(); updatedAt=LocalDateTime.now(); }
    @PreUpdate  public void pu(){ updatedAt=LocalDateTime.now(); }

    public static StartupBuilder builder(){ return new StartupBuilder(); }
    public static class StartupBuilder {
        private String nom,fondateur,secteur,phase,statut,couleur,initiales,description;
        private Integer progress,aiScore; private Incubateur incubateur;
        public StartupBuilder nom(String v){nom=v;return this;}
        public StartupBuilder fondateur(String v){fondateur=v;return this;}
        public StartupBuilder secteur(String v){secteur=v;return this;}
        public StartupBuilder phase(String v){phase=v;return this;}
        public StartupBuilder statut(String v){statut=v;return this;}
        public StartupBuilder couleur(String v){couleur=v;return this;}
        public StartupBuilder initiales(String v){initiales=v;return this;}
        public StartupBuilder description(String v){description=v;return this;}
        public StartupBuilder progress(Integer v){progress=v;return this;}
        public StartupBuilder aiScore(Integer v){aiScore=v;return this;}
        public StartupBuilder incubateur(Incubateur v){incubateur=v;return this;}
        public Startup build(){Startup s=new Startup();s.nom=nom;s.fondateur=fondateur;s.secteur=secteur;s.phase=phase;s.statut=statut;s.couleur=couleur;s.initiales=initiales;s.description=description;s.progress=progress;s.aiScore=aiScore;s.incubateur=incubateur;return s;}
    }
    public Long getId(){return id;} public String getNom(){return nom;} public String getFondateur(){return fondateur;}
    public String getSecteur(){return secteur;} public String getPhase(){return phase;} public String getStatut(){return statut;}
    public String getCouleur(){return couleur;} public String getInitiales(){return initiales;} public String getDescription(){return description;}
    public Integer getProgress(){return progress;} public Integer getAiScore(){return aiScore;}
    public Incubateur getIncubateur(){return incubateur;} public LocalDateTime getCreatedAt(){return createdAt;}
    public void setNom(String v){nom=v;} public void setFondateur(String v){fondateur=v;} public void setSecteur(String v){secteur=v;}
    public void setPhase(String v){phase=v;} public void setStatut(String v){statut=v;} public void setCouleur(String v){couleur=v;}
    public void setInitiales(String v){initiales=v;} public void setDescription(String v){description=v;}
    public void setProgress(Integer v){progress=v;} public void setAiScore(Integer v){aiScore=v;}
    public void setIncubateur(Incubateur v){incubateur=v;}
}