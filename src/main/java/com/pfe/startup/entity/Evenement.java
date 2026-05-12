package com.pfe.startup.entity;
import jakarta.persistence.*;
import java.time.LocalDate; import java.time.LocalTime;

@Entity @Table(name = "evenement")
public class Evenement {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String titre, type, lieu, description;
    private LocalDate date; private LocalTime heureDebut, heureFin;
    @ManyToOne @JoinColumn(name = "incubateur_id") private Incubateur incubateur;

    public static EvenementBuilder builder(){ return new EvenementBuilder(); }
    public static class EvenementBuilder {
        private String titre,type,lieu,description; private LocalDate date; private LocalTime heureDebut,heureFin; private Incubateur incubateur;
        public EvenementBuilder titre(String v){titre=v;return this;} public EvenementBuilder type(String v){type=v;return this;}
        public EvenementBuilder lieu(String v){lieu=v;return this;} public EvenementBuilder description(String v){description=v;return this;}
        public EvenementBuilder date(LocalDate v){date=v;return this;} public EvenementBuilder heureDebut(LocalTime v){heureDebut=v;return this;}
        public EvenementBuilder heureFin(LocalTime v){heureFin=v;return this;} public EvenementBuilder incubateur(Incubateur v){incubateur=v;return this;}
        public Evenement build(){Evenement e=new Evenement();e.titre=titre;e.type=type;e.lieu=lieu;e.description=description;e.date=date;e.heureDebut=heureDebut;e.heureFin=heureFin;e.incubateur=incubateur;return e;}
    }
    public Long getId(){return id;} public String getTitre(){return titre;} public String getType(){return type;}
    public String getLieu(){return lieu;} public String getDescription(){return description;}
    public LocalDate getDate(){return date;} public LocalTime getHeureDebut(){return heureDebut;} public LocalTime getHeureFin(){return heureFin;}
    public Incubateur getIncubateur(){return incubateur;}
}