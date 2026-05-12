package com.pfe.startup.dto;
public class EvaluationRequest {
    private Long startupId;
    private Integer scoreIA, scoreMarket, scoreTeam, scoreTech, scoreFinance;
    private String commentaire;
    public Long    getStartupId()    { return startupId; }
    public Integer getScoreIA()      { return scoreIA; }
    public Integer getScoreMarket()  { return scoreMarket; }
    public Integer getScoreTeam()    { return scoreTeam; }
    public Integer getScoreTech()    { return scoreTech; }
    public Integer getScoreFinance() { return scoreFinance; }
    public String  getCommentaire()  { return commentaire; }
    public void setStartupId(Long v)      { startupId=v; }
    public void setScoreIA(Integer v)     { scoreIA=v; }
    public void setScoreMarket(Integer v) { scoreMarket=v; }
    public void setScoreTeam(Integer v)   { scoreTeam=v; }
    public void setScoreTech(Integer v)   { scoreTech=v; }
    public void setScoreFinance(Integer v){ scoreFinance=v; }
    public void setCommentaire(String v)  { commentaire=v; }
}