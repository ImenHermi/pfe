package com.pfe.startup.dto;
public class EvaluationDTO {
    private Long id, startupId;
    private Integer scoreIA, scoreMarket, scoreTeam, scoreTech, scoreFinance;
    private String commentaire, statut, startupNom, evaluateur, createdAt;

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final EvaluationDTO d = new EvaluationDTO();
        public Builder id(Long v)            { d.id=v; return this; }
        public Builder startupId(Long v)     { d.startupId=v; return this; }
        public Builder scoreIA(Integer v)    { d.scoreIA=v; return this; }
        public Builder scoreMarket(Integer v){ d.scoreMarket=v; return this; }
        public Builder scoreTeam(Integer v)  { d.scoreTeam=v; return this; }
        public Builder scoreTech(Integer v)  { d.scoreTech=v; return this; }
        public Builder scoreFinance(Integer v){ d.scoreFinance=v; return this; }
        public Builder commentaire(String v) { d.commentaire=v; return this; }
        public Builder statut(String v)      { d.statut=v; return this; }
        public Builder startupNom(String v)  { d.startupNom=v; return this; }
        public Builder evaluateur(String v)  { d.evaluateur=v; return this; }
        public Builder createdAt(String v)   { d.createdAt=v; return this; }
        public EvaluationDTO build() { return d; }
    }
    public Long    getId()           { return id; }
    public Long    getStartupId()    { return startupId; }
    public Integer getScoreIA()      { return scoreIA; }
    public Integer getScoreMarket()  { return scoreMarket; }
    public Integer getScoreTeam()    { return scoreTeam; }
    public Integer getScoreTech()    { return scoreTech; }
    public Integer getScoreFinance() { return scoreFinance; }
    public String  getCommentaire()  { return commentaire; }
    public String  getStatut()       { return statut; }
    public String  getStartupNom()   { return startupNom; }
    public String  getEvaluateur()   { return evaluateur; }
    public String  getCreatedAt()    { return createdAt; }
}