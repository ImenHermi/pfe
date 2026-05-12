package com.pfe.startup.dto;
public class StartupDTO {
    private Long id;
    private String nom, fondateur, secteur, phase, statut, statusLabel, couleur, initiales, description, createdAt;
    private Integer progress, aiScore;

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final StartupDTO d = new StartupDTO();
        public Builder id(Long v)            { d.id=v; return this; }
        public Builder nom(String v)         { d.nom=v; return this; }
        public Builder fondateur(String v)   { d.fondateur=v; return this; }
        public Builder secteur(String v)     { d.secteur=v; return this; }
        public Builder phase(String v)       { d.phase=v; return this; }
        public Builder statut(String v)      { d.statut=v; return this; }
        public Builder statusLabel(String v) { d.statusLabel=v; return this; }
        public Builder couleur(String v)     { d.couleur=v; return this; }
        public Builder initiales(String v)   { d.initiales=v; return this; }
        public Builder description(String v) { d.description=v; return this; }
        public Builder createdAt(String v)   { d.createdAt=v; return this; }
        public Builder progress(Integer v)   { d.progress=v; return this; }
        public Builder aiScore(Integer v)    { d.aiScore=v; return this; }
        public StartupDTO build() { return d; }
    }
    public Long    getId()          { return id; }
    public String  getNom()         { return nom; }
    public String  getFondateur()   { return fondateur; }
    public String  getSecteur()     { return secteur; }
    public String  getPhase()       { return phase; }
    public String  getStatut()      { return statut; }
    public String  getStatusLabel() { return statusLabel; }
    public String  getCouleur()     { return couleur; }
    public String  getInitiales()   { return initiales; }
    public String  getDescription() { return description; }
    public String  getCreatedAt()   { return createdAt; }
    public Integer getProgress()    { return progress; }
    public Integer getAiScore()     { return aiScore; }
}