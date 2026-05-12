package com.pfe.startup.dto;
import java.util.List;
public class DashboardStatsDTO {
    private long totalStartups, startupsActives, startupsEnAttente, startupsTerminees;
    private double scoreIAMoyen;
    private List<SecteurStatDTO> secteurs;

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final DashboardStatsDTO d = new DashboardStatsDTO();
        public Builder totalStartups(long v)     { d.totalStartups=v; return this; }
        public Builder startupsActives(long v)   { d.startupsActives=v; return this; }
        public Builder startupsEnAttente(long v) { d.startupsEnAttente=v; return this; }
        public Builder startupsTerminees(long v) { d.startupsTerminees=v; return this; }
        public Builder scoreIAMoyen(double v)    { d.scoreIAMoyen=v; return this; }
        public Builder secteurs(List<SecteurStatDTO> v){ d.secteurs=v; return this; }
        public DashboardStatsDTO build() { return d; }
    }
    public long   getTotalStartups()     { return totalStartups; }
    public long   getStartupsActives()   { return startupsActives; }
    public long   getStartupsEnAttente() { return startupsEnAttente; }
    public long   getStartupsTerminees() { return startupsTerminees; }
    public double getScoreIAMoyen()      { return scoreIAMoyen; }
    public List<SecteurStatDTO> getSecteurs(){ return secteurs; }
}