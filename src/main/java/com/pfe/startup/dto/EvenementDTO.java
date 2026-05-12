package com.pfe.startup.dto;
public class EvenementDTO {
    private Long id;
    private String titre, type, typeLabel, date, day, month, heureDebut, heureFin, lieu, description;

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final EvenementDTO d = new EvenementDTO();
        public Builder id(Long v)           { d.id=v; return this; }
        public Builder titre(String v)      { d.titre=v; return this; }
        public Builder type(String v)       { d.type=v; return this; }
        public Builder typeLabel(String v)  { d.typeLabel=v; return this; }
        public Builder date(String v)       { d.date=v; return this; }
        public Builder day(String v)        { d.day=v; return this; }
        public Builder month(String v)      { d.month=v; return this; }
        public Builder heureDebut(String v) { d.heureDebut=v; return this; }
        public Builder heureFin(String v)   { d.heureFin=v; return this; }
        public Builder lieu(String v)       { d.lieu=v; return this; }
        public Builder description(String v){ d.description=v; return this; }
        public EvenementDTO build() { return d; }
    }
    public Long   getId()          { return id; }
    public String getTitre()       { return titre; }
    public String getType()        { return type; }
    public String getTypeLabel()   { return typeLabel; }
    public String getDate()        { return date; }
    public String getDay()         { return day; }
    public String getMonth()       { return month; }
    public String getHeureDebut()  { return heureDebut; }
    public String getHeureFin()    { return heureFin; }
    public String getLieu()        { return lieu; }
    public String getDescription() { return description; }
}