package com.pfe.startup.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "incubateur")
public class Incubateur {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    @OneToOne @JoinColumn(name = "user_id")
    private User user;
    public Incubateur() {}
    public Long getId()   { return id; }
    public String getNom(){ return nom; }
    public User getUser() { return user; }
    public void setId(Long v)    { this.id = v; }
    public void setNom(String v) { this.nom = v; }
    public void setUser(User v)  { this.user = v; }
}