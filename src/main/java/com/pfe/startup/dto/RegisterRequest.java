package com.pfe.startup.dto;

public class RegisterRequest {

    private String nom;
    private String prenom;
    private String email;
    private String password;
    private String role;

    // PORTEUR
    private String telephone;
    private String ville;
    private String startup;
    private String secteur;

    // INCUBATEUR
    private String nomOrganisation;
    private String secteurIncubateur;
    private String nbStartups;

    // ADMIN / EXPERT
    private String roleAdmin;

    // ===== GETTERS =====

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getVille() {
        return ville;
    }

    public String getStartup() {
        return startup;
    }

    public String getSecteur() {
        return secteur;
    }

    public String getNomOrganisation() {
        return nomOrganisation;
    }

    public String getSecteurIncubateur() {
        return secteurIncubateur;
    }

    public String getNbStartups() {
        return nbStartups;
    }

    public String getRoleAdmin() {
        return roleAdmin;
    }

    // ===== SETTERS =====

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public void setStartup(String startup) {
        this.startup = startup;
    }

    public void setSecteur(String secteur) {
        this.secteur = secteur;
    }

    public void setNomOrganisation(String nomOrganisation) {
        this.nomOrganisation = nomOrganisation;
    }

    public void setSecteurIncubateur(String secteurIncubateur) {
        this.secteurIncubateur = secteurIncubateur;
    }

    public void setNbStartups(String nbStartups) {
        this.nbStartups = nbStartups;
    }

    public void setRoleAdmin(String roleAdmin) {
        this.roleAdmin = roleAdmin;
    }
}