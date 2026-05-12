package com.pfe.startup.dto;
public class DocumentDTO {
    private Long id, startupId;
    private String nom, type, taille, chemin, statut, startupNom, uploadedAt;

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final DocumentDTO d = new DocumentDTO();
        public Builder id(Long v)          { d.id=v; return this; }
        public Builder startupId(Long v)   { d.startupId=v; return this; }
        public Builder nom(String v)       { d.nom=v; return this; }
        public Builder type(String v)      { d.type=v; return this; }
        public Builder taille(String v)    { d.taille=v; return this; }
        public Builder chemin(String v)    { d.chemin=v; return this; }
        public Builder statut(String v)    { d.statut=v; return this; }
        public Builder startupNom(String v){ d.startupNom=v; return this; }
        public Builder uploadedAt(String v){ d.uploadedAt=v; return this; }
        public DocumentDTO build() { return d; }
    }
    public Long   getId()         { return id; }
    public Long   getStartupId()  { return startupId; }
    public String getNom()        { return nom; }
    public String getType()       { return type; }
    public String getTaille()     { return taille; }
    public String getChemin()     { return chemin; }
    public String getStatut()     { return statut; }
    public String getStartupNom() { return startupNom; }
    public String getUploadedAt() { return uploadedAt; }
    public void   setStatut(String v){ statut=v; }
}