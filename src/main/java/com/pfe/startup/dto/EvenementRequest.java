package com.pfe.startup.dto;
import java.time.LocalDate;
import java.time.LocalTime;
public class EvenementRequest {
    private String titre, type, lieu, description;
    private LocalDate date;
    private LocalTime heureDebut, heureFin;
    public String    getTitre()       { return titre; }
    public String    getType()        { return type; }
    public String    getLieu()        { return lieu; }
    public String    getDescription() { return description; }
    public LocalDate getDate()        { return date; }
    public LocalTime getHeureDebut()  { return heureDebut; }
    public LocalTime getHeureFin()    { return heureFin; }
    public void setTitre(String v)       { titre=v; }
    public void setType(String v)        { type=v; }
    public void setLieu(String v)        { lieu=v; }
    public void setDescription(String v) { description=v; }
    public void setDate(LocalDate v)     { date=v; }
    public void setHeureDebut(LocalTime v){ heureDebut=v; }
    public void setHeureFin(LocalTime v) { heureFin=v; }
}