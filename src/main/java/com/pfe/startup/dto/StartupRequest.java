package com.pfe.startup.dto;
public class StartupRequest {
    private String nom, fondateur, secteur, phase, statut, description;
    private Integer progress, aiScore;
    public String  getNom()         { return nom; }
    public String  getFondateur()   { return fondateur; }
    public String  getSecteur()     { return secteur; }
    public String  getPhase()       { return phase; }
    public String  getStatut()      { return statut; }
    public String  getDescription() { return description; }
    public Integer getProgress()    { return progress; }
    public Integer getAiScore()     { return aiScore; }
    public void setNom(String v)         { nom=v; }
    public void setFondateur(String v)   { fondateur=v; }
    public void setSecteur(String v)     { secteur=v; }
    public void setPhase(String v)       { phase=v; }
    public void setStatut(String v)      { statut=v; }
    public void setDescription(String v) { description=v; }
    public void setProgress(Integer v)   { progress=v; }
    public void setAiScore(Integer v)    { aiScore=v; }
}