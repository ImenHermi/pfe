package com.pfe.startup.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name = "evaluation")
public class Evaluation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private Integer scoreIA, scoreMarket, scoreTeam, scoreTech, scoreFinance;
    private String commentaire, statut;
    @ManyToOne @JoinColumn(name = "startup_id") private Startup startup;
    @ManyToOne @JoinColumn(name = "evaluateur_id") private User evaluateur;
    @Column(updatable=false) private LocalDateTime createdAt;
    @PrePersist public void pp(){ createdAt=LocalDateTime.now(); }

    public static EvaluationBuilder builder(){ return new EvaluationBuilder(); }
    public static class EvaluationBuilder {
        private Integer scoreIA,scoreMarket,scoreTeam,scoreTech,scoreFinance; private String commentaire,statut; private Startup startup; private User evaluateur;
        public EvaluationBuilder scoreIA(Integer v){scoreIA=v;return this;} public EvaluationBuilder scoreMarket(Integer v){scoreMarket=v;return this;}
        public EvaluationBuilder scoreTeam(Integer v){scoreTeam=v;return this;} public EvaluationBuilder scoreTech(Integer v){scoreTech=v;return this;}
        public EvaluationBuilder scoreFinance(Integer v){scoreFinance=v;return this;} public EvaluationBuilder commentaire(String v){commentaire=v;return this;}
        public EvaluationBuilder statut(String v){statut=v;return this;} public EvaluationBuilder startup(Startup v){startup=v;return this;}
        public EvaluationBuilder evaluateur(User v){evaluateur=v;return this;}
        public Evaluation build(){Evaluation e=new Evaluation();e.scoreIA=scoreIA;e.scoreMarket=scoreMarket;e.scoreTeam=scoreTeam;e.scoreTech=scoreTech;e.scoreFinance=scoreFinance;e.commentaire=commentaire;e.statut=statut;e.startup=startup;e.evaluateur=evaluateur;return e;}
    }
    public Long getId(){return id;} public Integer getScoreIA(){return scoreIA;} public Integer getScoreMarket(){return scoreMarket;}
    public Integer getScoreTeam(){return scoreTeam;} public Integer getScoreTech(){return scoreTech;} public Integer getScoreFinance(){return scoreFinance;}
    public String getCommentaire(){return commentaire;} public String getStatut(){return statut;}
    public Startup getStartup(){return startup;} public User getEvaluateur(){return evaluateur;} public LocalDateTime getCreatedAt(){return createdAt;}
    public void setScoreIA(Integer v){scoreIA=v;} public void setAiScore(int v){scoreIA=v;}
}